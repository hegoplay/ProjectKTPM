package iuh.fit.se.dto.customer;

import iuh.fit.se.model.BankAccount;
import lombok.Data;

@Data
public class CustomerCreateDTO {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    
    // Customer-specific fields
    private int orderCount;
    private BankAccount bank;
}