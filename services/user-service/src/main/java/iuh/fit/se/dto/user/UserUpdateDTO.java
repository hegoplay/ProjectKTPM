package iuh.fit.se.dto.user;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    
}