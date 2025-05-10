package iuh.fit.se.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.TypeAlias;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TypeAlias("CUSTOMER") // Quan trọng!
@Builder
public class Customer extends User {
	
    private int orderCount;
    private List<Address> address;
    private BankAccount bank;
    
}
