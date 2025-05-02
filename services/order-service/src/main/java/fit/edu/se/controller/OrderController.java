package fit.edu.se.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fit.edu.se.dto.order.OrderRequestDto;
import fit.edu.se.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
	
	private final OrderService orderService;
	
	@GetMapping(path = "/{id}")
	public Mono<Void> getOrder(@PathVariable String id) {
		return Mono.just(1).doOnNext(x -> log.info("TestAPI")).then();
	}
	
	@PostMapping
	public Mono<String> createOrderRequest(@RequestBody Mono<OrderRequestDto> orderRequestDto) {
		return orderService.createNewOrderRequest(orderRequestDto)
				.doOnNext(x -> log.info("TestAPI"));
	}
	
	@GetMapping(path= "count")
	public Mono<Long> getCountOrder() {
		return orderService.getCountOrder();
	}
	
}
