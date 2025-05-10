package iuh.fit.se.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PROTECTED)
public class Address {
	String addressId;
	String recipientName;
	String recipientPhone;
	String recipientAddress;
	AddressType addressType;

	public static enum AddressType {
		NORMAL, DEFAULT, DELIVERY
	}

}
