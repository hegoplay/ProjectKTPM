package iuh.fit.se.controller;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iuh.fit.se.dto.user.UserResponseDTO;
import iuh.fit.se.model.Customer;
import iuh.fit.se.model.User;
import iuh.fit.se.service.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@Validated
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	@GetMapping("/{id}")
    public UserResponseDTO getCustomerById(@PathVariable String id) {
        return userService.getUserById(id);
    }
	
	
	
	private String extractRealmIdFromJwt(Jwt jwt) {
        String issuer = jwt.getClaimAsString("iss");
        if (issuer == null) {
            throw new IllegalStateException("Issuer claim is missing in JWT");
        }
        // Giả sử issuer có dạng http://<host>/realms/<realmId>
        String[] parts = issuer.split("/");
        return parts[parts.length - 1]; // Lấy phần cuối cùng là realmName
    }
}
