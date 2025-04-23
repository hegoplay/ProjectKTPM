package iuh.fit.se.model;

import java.util.List;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;

@Data
@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
@lombok.experimental.FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@DynamoDbBean
@JsonSerialize
@JsonDeserialize
public class Images {
	String coverImage;
	List<String> imageList;
	String video;
	
	public void addImage(String image) {
		if (imageList == null) {
			imageList = new java.util.ArrayList<>();
		}
		imageList.add(image);
	}
	public void removeImage(String image) {
		if (imageList != null) {
			imageList.remove(image);
		}
	}
}
