package iuh.fit.se.model.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class CreateProductRequestDto{
	private String name;
	private Double price;
	private Integer stock;
	private String description;
	private String vendorId;
	private List<String> category;
//	private MultipartFile image;
//	private MultipartFile[] images;
//	private MultipartFile video;
}
