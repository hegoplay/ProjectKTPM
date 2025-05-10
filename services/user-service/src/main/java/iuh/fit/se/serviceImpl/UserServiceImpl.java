package iuh.fit.se.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

import iuh.fit.se.dto.user.UserResponseDTO;
import iuh.fit.se.dto.user.UserUpdateDTO;
import iuh.fit.se.mapper.UserMapper;
import iuh.fit.se.mapper.UserRepresentationMapper;
import iuh.fit.se.model.User;
import iuh.fit.se.repository.UserRepository;
import iuh.fit.se.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class UserServiceImpl implements UserService {

	private final Keycloak keycloak;
	private final UserRepository userRepository;
	private final UserMapper userMapper;
	private final UserRepresentationMapper userRepresentationMapper;

	@Override
	public UserResponseDTO getUserById(String userId) {
		// TODO Auto-generated method stub
		return userRepository.findById(userId).map(user -> userMapper.toUserResponseDTO(user))
				.orElseThrow(() -> new RuntimeException("User not found"));
	}

	@Override
	public UserResponseDTO updateUser(String userId, String realmId, UserUpdateDTO userDto) {

		Optional<User> existingCustomer = userRepository.findById(userId);
		if (existingCustomer.isPresent()) {
			User user = existingCustomer.get();
			// Cập nhật thông tin khách hàng

			userMapper.updateUser(user, userDto);
			UserRepresentation userRepresentation = userRepresentationMapper.toUserRepresentation(user);
			userRepresentation.setId(user.getUserId());
			userRepresentation.setAttributes(Map.of("phone", List.of(user.getPhoneNumber())));

			keycloak.realm(realmId).users().get(user.getUserId()).update(userRepresentation);
			userRepository.save(user);

			return userMapper.toUserResponseDTO(user);
		}
		return null;
	}

	@Override
	public boolean deleteUser(String id, String realmId) {
		Optional<User> existingCustomer = userRepository.findById(id);
		if (existingCustomer.isPresent()) {
			keycloak.realm(realmId).users().get(id).remove();
			userRepository.deleteById(id);
			return true;
		}

		return false;
	}
}
