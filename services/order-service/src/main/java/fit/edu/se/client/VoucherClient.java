package fit.edu.se.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;

import fit.edu.se.dto.voucher.VoucherResponseDto;
import reactor.core.publisher.Mono;

@Component
public class VoucherClient {
	private final WebClient webClient;
	
	public VoucherClient(WebClient.Builder webClientBuilder) {
		this.webClient = webClientBuilder.baseUrl("http://voucher-service").build();
		
	}
	
	private Mono<ClientResponse> jwtFilter(ClientRequest request, ExchangeFunction next) {
        return Mono.deferContextual(ctx -> {
            // Lấy JWT từ context hoặc sử dụng giá trị mặc định
            String jwt = ctx.getOrDefault("jwt", "").toString();
            
            // Tạo request mới nếu có JWT
            ClientRequest filteredRequest = jwt.isEmpty()
                ? request
                : ClientRequest.from(request)
                    .header("Authorization", "Bearer " + jwt)
                    .build();
            
            return next.exchange(filteredRequest);
        });
    }
	
	
	public Mono<VoucherResponseDto> getVoucherById(String voucherId) {
		return webClient.get()
				.uri("/api/vouchers/{voucherId}", voucherId)
				.retrieve()
				.bodyToMono(VoucherResponseDto.class);
	}
	public Mono<VoucherResponseDto> decrementUsesCount(String voucherId) {
		return webClient.put()
				.uri(UriBuilder -> UriBuilder.path("/api/vouchers/{voucherId}/increase-uses-count")
						.queryParam("usesCount", -1)
						.build(voucherId))
				.retrieve()
				.bodyToMono(VoucherResponseDto.class);
	}
	
}
