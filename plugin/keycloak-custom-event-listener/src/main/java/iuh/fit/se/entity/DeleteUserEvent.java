package iuh.fit.se.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeleteUserEvent {
	private String eventType;
	private String userId;
	private String realmId;

}