package iuh.fit.se.provider;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.jboss.logging.Logger;
import org.keycloak.events.Event;
import org.keycloak.events.EventListenerProvider;
import org.keycloak.events.EventType;
import org.keycloak.events.admin.AdminEvent;
import org.keycloak.events.admin.OperationType;
import org.keycloak.events.admin.ResourceType;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.RoleModel;
import org.keycloak.models.UserModel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import iuh.fit.se.entity.DeleteUserEvent;
import iuh.fit.se.entity.UserEvent;

public class CustomEventListenerProvider implements EventListenerProvider {
    private static final Logger log = Logger.getLogger(CustomEventListenerProvider.class);
    private final KeycloakSession session;
    private final String rabbitmqHost;
    private final int rabbitmqPort;
    private final String rabbitmqUsername;
    private final String rabbitmqPassword;
    private final String queueName = "user-events";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public CustomEventListenerProvider(KeycloakSession session) {
        this.session = session;
        this.rabbitmqHost = System.getenv("RABBITMQ_HOST");
        this.rabbitmqPort = Integer.parseInt(System.getenv("RABBITMQ_PORT"));
        this.rabbitmqUsername = System.getenv("RABBITMQ_USERNAME");
        this.rabbitmqPassword = System.getenv("RABBITMQ_PASSWORD");
    }

    @Override
    public void onEvent(Event event) {
        if (EventType.REGISTER.equals(event.getType()) || 
            EventType.UPDATE_PROFILE.equals(event.getType()) ||
            EventType.UPDATE_CREDENTIAL.equals(event.getType()) ||
            EventType.UPDATE_EMAIL.equals(event.getType())) {
            log.infof("Event %s detected for user %s", event.getType(), event.getUserId());
            sendToRabbitMQ(event);
        }
    }

    @Override
    public void onEvent(AdminEvent adminEvent, boolean includeRepresentation) {
        if (ResourceType.USER.equals(adminEvent.getResourceType())) {
            if (OperationType.CREATE.equals(adminEvent.getOperationType()) || 
                OperationType.UPDATE.equals(adminEvent.getOperationType())) {
                log.infof("Admin event %s on user %s", adminEvent.getOperationType(), adminEvent.getResourcePath());
                sendToRabbitMQ(adminEvent);
            } else if (OperationType.DELETE.equals(adminEvent.getOperationType())) {
                log.infof("Admin DELETE event on user %s", adminEvent.getResourcePath());
                sendDeleteToRabbitMQ(adminEvent);
            }
        }
    }

    private void sendToRabbitMQ(Event event) {
        RealmModel realm = session.realms().getRealm(event.getRealmId());
        UserModel user = session.users().getUserById(realm, event.getUserId());

        try {
        	
        	// Lấy realm roles
        	List<String> allRealmRoles = getAllUserRoles(user, realm);

            // Lấy client roles (nếu có clientId)
        	
            String payload = objectMapper.writeValueAsString(new UserEvent(
                event.getType().name(),
                event.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getFirstAttribute("phone"),
                event.getRealmName(),
                event.getClientId(),
                allRealmRoles
            ));
            publishToQueue(payload);
            log.infof("Sent event %s to RabbitMQ", event.getType());
        } catch (Exception e) {
            log.error("Failed to send event to RabbitMQ", e);
        }
    }

    private void sendToRabbitMQ(AdminEvent adminEvent) {
        try {
            String userId = adminEvent.getResourcePath().split("/")[1];
            RealmModel realm = session.realms().getRealm(adminEvent.getRealmId());
            UserModel user = session.users().getUserById(realm, userId);
            
            List<String> allRealmRoles = getAllUserRoles(user, realm);
            
            String payload = objectMapper.writeValueAsString(new UserEvent(
                adminEvent.getOperationType().name(),
                userId,
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getFirstAttribute("phone"),
                adminEvent.getRealmName(),
                null,
                allRealmRoles
            ));
            publishToQueue(payload);
            log.infof("Sent admin event %s to RabbitMQ", adminEvent.getOperationType());
        } catch (Exception e) {
            log.error("Failed to send admin event to RabbitMQ", e);
        }
    }

    private void sendDeleteToRabbitMQ(AdminEvent adminEvent) {
        try {
            String userId = adminEvent.getResourcePath().split("/")[1];
            String payload = objectMapper.writeValueAsString(new DeleteUserEvent(
                adminEvent.getOperationType().name(),
                userId,
                adminEvent.getRealmId()
            ));
            publishToQueue(payload);
            log.infof("Sent DELETE event for user %s to RabbitMQ", userId);
        } catch (Exception e) {
            log.error("Failed to send DELETE event to RabbitMQ", e);
        }
    }

    private void publishToQueue(String message) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(rabbitmqHost);
        factory.setPort(rabbitmqPort);
        factory.setUsername(rabbitmqUsername);
        factory.setPassword(rabbitmqPassword);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            channel.queueDeclare(queueName, true, false, false, null);
            channel.basicPublish("", queueName, null, message.getBytes("UTF-8"));
        }
    }

    private List<String> getAllUserRoles(UserModel user, RealmModel realm) {
        Set<String> allRoles = new HashSet<>();

        // Lấy roles trực tiếp từ User và các sub-roles
        user.getRoleMappingsStream()
            .filter(role -> role.getContainer() instanceof RealmModel)
            .forEach(role -> {
                allRoles.add(role.getName());
                allRoles.addAll(getAllSubRoles(role, realm));
            });

        // Lấy roles từ tất cả Groups của User và các sub-roles
        user.getGroupsStream().forEach(group -> {
            group.getRoleMappingsStream()
                .filter(role -> role.getContainer() instanceof RealmModel)
                .forEach(role -> {
                    allRoles.add(role.getName());
                    allRoles.addAll(getAllSubRoles(role, realm));
                });
        });

        // Lấy roles từ các nhóm mặc định của realm và các sub-roles
        realm.getDefaultGroupsStream().forEach(group -> {
            group.getRoleMappingsStream()
                .filter(role -> role.getContainer() instanceof RealmModel)
                .forEach(role -> {
                    allRoles.add(role.getName());
                    allRoles.addAll(getAllSubRoles(role, realm));
                });
        });

        return new ArrayList<>(allRoles);
    }

    private Set<String> getAllSubRoles(RoleModel role, RealmModel realm) {
        Set<String> subRoles = new HashSet<>();
        if (role.isComposite()) {
            role.getCompositesStream()
                .filter(subRole -> subRole.getContainer() instanceof RealmModel)
                .forEach(subRole -> {
                    subRoles.add(subRole.getName());
                    subRoles.addAll(getAllSubRoles(subRole, realm));
                });
        }
        return subRoles;
    }
    
    @Override
    public void close() {
    }
}