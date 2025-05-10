package iuh.fit.se.service;

import iuh.fit.se.dto.user.UserResponseDTO;
import iuh.fit.se.dto.user.UserUpdateDTO;

public interface UserService {
	UserResponseDTO getUserById(String userId);
	UserResponseDTO updateUser(String userId, String realmId,  UserUpdateDTO userDto);
	boolean deleteUser(String userId, String realmId);
}
