package fit.edu.se.client;

import org.springframework.web.reactive.function.client.WebClient;

import fit.edu.se.dto.user.CustomerResponseDTO;
import fit.edu.se.dto.user.UserResponseDTO;
import fit.edu.se.dto.user.VendorResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
public class UserClient {
	private final WebClient webClient;

	public UserClient(WebClient.Builder webClientBuilder) {
		this.webClient = webClientBuilder.baseUrl("http://user-service").build();
	}

	public Mono<UserResponseDTO> getUserById(String userId) {
	    return webClient.get()
	        .uri("/api/users/{userId}", userId)
	        .retrieve()
	        .bodyToMono(UserResponseDTO.class)
	        .onErrorResume(e -> {
	        	return Mono.error(new RuntimeException("Failed to fetch user: " + e.getMessage()));
	        });
	}
	
	public Mono<CustomerResponseDTO> getCustomerById(String id) {
		return webClient.get()
				.uri("/api/users/customers/{id}", id)
				.retrieve()
				.bodyToMono(CustomerResponseDTO.class)	        
				.onErrorResume(e -> {
		        	return Mono.error(new RuntimeException("Failed to fetch customer: " + e.getMessage()));
		        });
	}
	
	public Mono<VendorResponseDto> getVendorById(String id) {
		return webClient.get()
				.uri("/api/users/vendors/{id}", id)
				.retrieve()
				.bodyToMono(VendorResponseDto.class)	        
				.onErrorResume(e -> {
		        	return Mono.error(new RuntimeException("Failed to fetch vendor: " + e.getMessage()));
		        });
	}
	
}
