package iuh.fit.se.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
	// Convert from CreateProductRequestDto to SanPham
	@Mapping(target = "id", ignore = true) // Ignore the id field in the target entity	
	@Mapping(target = "images", ignore = true) // Ignore the images field in the target entity
	iuh.fit.se.model.Product toEntity(iuh.fit.se.model.dto.CreateProductRequestDto dto);

	// Convert from SanPham to CreateProductRequestDto
//	@Mapping(target = "images", ignore = true) // Ignore the images field in the target entity
	iuh.fit.se.model.dto.CreateProductRequestDto toDto(iuh.fit.se.model.Product sanPham);
}
