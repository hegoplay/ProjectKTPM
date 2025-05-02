package fit.edu.se.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import fit.edu.se.dto.product.ProductResponseDto;
import reactor.core.publisher.Mono;

@Component
public class ProductClient {
	private final WebClient webClient;
	
	public ProductClient(WebClient.Builder webClientBuilder) {
		this.webClient = webClientBuilder.baseUrl("http://product-service").build();
		
	}
	
	public Mono<ProductResponseDto> getProductById(String productId) {
		return webClient.get()
				.uri("/api/products/{productId}", productId)
				.retrieve()
				.bodyToMono(ProductResponseDto.class);
	}
}
