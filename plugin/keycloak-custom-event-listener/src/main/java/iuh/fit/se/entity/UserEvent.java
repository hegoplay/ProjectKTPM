package iuh.fit.se.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserEvent {
	private String eventType;
	private String userId;
	private String username;
	private String email;
	private String firstName;
	private String lastName;
	private String phone;
	private String realmId;
	private String clientId;

	private List<String> realmRoles;

}