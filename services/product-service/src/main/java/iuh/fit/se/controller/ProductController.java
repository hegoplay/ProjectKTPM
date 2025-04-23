package iuh.fit.se.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iuh.fit.se.model.dto.CreateProductRequestDto;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
	
	@Value("${aws.region}")
	private String awsRegion;
	
	private final iuh.fit.se.service.ProductService productService;
	
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Void> createProduct(
			@ModelAttribute CreateProductRequestDto createSanPhamRequestDto) {
		// Logic to create a product
		productService.createProduct(createSanPhamRequestDto);
		return ResponseEntity.ok().build();
	}
}
