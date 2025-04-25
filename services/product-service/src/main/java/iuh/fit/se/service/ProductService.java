package iuh.fit.se.service;

import org.springframework.data.domain.Pageable;

import iuh.fit.se.model.dto.CustomPage;
import iuh.fit.se.model.dto.product.ProductCreateRequestDto;
import iuh.fit.se.model.dto.product.ProductResponseDto;
import iuh.fit.se.model.dto.product.ProductUpdateRequestDto;
import iuh.fit.se.model.dto.product.SearchCriteria;
import reactor.core.publisher.Mono;

public interface ProductService {
	Mono<ProductResponseDto> createProduct(ProductCreateRequestDto dto);
	Mono<ProductResponseDto> getProductById(String id);
	Mono<Void> updateProduct(String id, ProductUpdateRequestDto dto);
	Mono<Void> deleteProduct(String id);
	Mono<Void> toggleHideProduct(String id,boolean isHide);
	Mono<ProductResponseDto> updateAvgRating(String id, Double avgRating);
	Mono<CustomPage<ProductResponseDto>> searchProducts(SearchCriteria criteria, Pageable pageable);
}
