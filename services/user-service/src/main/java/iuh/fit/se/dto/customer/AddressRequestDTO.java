package iuh.fit.se.dto.customer;

import iuh.fit.se.model.AddressType;

public record AddressRequestDTO(
		String recipientName,
		String recipientPhone,
		String recipientAddress,
		AddressType addressType
		) {

}
