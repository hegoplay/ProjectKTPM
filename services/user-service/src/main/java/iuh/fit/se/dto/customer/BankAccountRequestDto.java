package iuh.fit.se.dto.customer;

import java.time.LocalDate;

public record BankAccountRequestDto(
		String bankNumber, 
		LocalDate dueDate, 
		String ownerName,
		String address,
		Integer zipCode) {

}
