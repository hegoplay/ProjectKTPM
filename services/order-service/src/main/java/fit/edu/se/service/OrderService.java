package fit.edu.se.service;

import fit.edu.se.dto.order.OrderRequestDto;
import reactor.core.publisher.Mono;

public interface OrderService {
//	kết quả trả về là đường dẫn ảnh của vnpay có liên kết tới sepay
	Mono<String> createNewOrderRequest(Mono<OrderRequestDto> orderRequest);
	Mono<Void> insertOrderDetail(Mono<OrderRequestDto> orderRequest);
	Mono<Long> getCountOrder();
}
