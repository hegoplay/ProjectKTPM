package fit.edu.se.serviceImpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.redisson.api.RMapReactive;
import org.redisson.api.RedissonReactiveClient;
import org.redisson.codec.TypedJsonJacksonCodec;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

import fit.edu.se.client.ProductClient;
import fit.edu.se.client.VoucherClient;
import fit.edu.se.config.RabbitMQConfig;
import fit.edu.se.dto.order.OrderRequestDto;
import fit.edu.se.dto.product.ProductResponseDto;
import fit.edu.se.dto.voucher.VoucherEnum;
import fit.edu.se.mapper.AddressMapper;
import fit.edu.se.mapper.OrderDetailMapper;
import fit.edu.se.mapper.OrderMapper;
import fit.edu.se.model.Address;
import fit.edu.se.model.Order;
import fit.edu.se.model.OrderDetail;
import fit.edu.se.model.OrderState;
import fit.edu.se.model.statePattern.PendingState;
import fit.edu.se.repo.AddressRepository;
import fit.edu.se.repo.OrderDetailRepository;
import fit.edu.se.repo.OrderRepository;
import fit.edu.se.service.OrderService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final OrderMapper orderMapper;
	private final AddressMapper addressMapper;
	private final OrderDetailMapper orderDetailMapper;

	private final OrderRepository orderRepository;
	private final OrderDetailRepository orderDetailRepository;
	private final AddressRepository addressRepository;

	private final ProductClient productClient;
	private final RedissonReactiveClient redissonReactiveClient;
	private final VoucherClient voucherClient;
	private String ORDER_CREATE_REQUEST_MAP = "order_create_request_map";
	private RMapReactive<String, OrderRequestDto> orderCreateRequestMap;
	private final ReactiveTransactionManager transactionManager;

	private record OrderDetailTemp(ProductResponseDto product, Integer count) {}
	
	@PostConstruct
	public void init() {
		orderCreateRequestMap = redissonReactiveClient.getMap(ORDER_CREATE_REQUEST_MAP, 
				new TypedJsonJacksonCodec(String.class, OrderRequestDto.class));
	}

	@Override
	public Mono<String> createNewOrderRequest(Mono<OrderRequestDto> orderRequest) {
	    // TODO Auto-generated method stub
	    
	    return orderRequest
	    		.filterWhen(dto -> orderRepository.findById(dto.getOrderId())
	                    .hasElement()
	                    .map(exists -> !exists)) // Chỉ giữ dto nếu orderId không tồn tại
	        .flatMap(dto -> 
	            Flux.fromIterable(dto.getOrderDetails())
	                .flatMap(od -> {
	                    return productClient.getProductById(od.productId())
	                            .switchIfEmpty(Mono.error(
	                            		new RuntimeException("Product not found: " + od.productId())))
	                            .flatMap(product -> {
	                                if (od.quantity() > product.getStock()) {
	                                    return Mono.error(
	                                    		new RuntimeException("Product out of stock: " + od.productId()
	                                    	));
	                                }
	                                return Mono.just(new OrderDetailTemp(product, od.quantity()));
	                            });
	                })
	                .collectList()
//	                .thenReturn("ok")
	                .flatMap(products -> {
	                    if (dto.getTotalPrice() == null) {
	                        return voucherClient.getVoucherById(dto.getVoucherId())
	                                .switchIfEmpty(Mono.error(new RuntimeException("Voucher not found: " + dto.getVoucherId())))
	                            .flatMap(voucher -> {
	                            	Integer totalPrice = products.stream().mapToInt(p -> 
                            		(int)Math.round(p.product.getPrice() * p.count)).sum();
	                                if (voucher.getMinPriceRequired() > totalPrice) 
	                                {
	                                    return Mono.error(new RuntimeException("Invalid voucher discount"));
	                                }
	                                if (voucher.getVoucherType() == VoucherEnum.PERCENT) {
	                                    dto.setTotalPrice((int)Math.round(totalPrice - (totalPrice * voucher.getPercentDiscount() / 100)));
	                                } else if (voucher.getVoucherType() == VoucherEnum.VALUE) {
	                                    dto.setTotalPrice((int)Math.round(totalPrice - voucher.getValueDiscount()));
	                                }
	                                log.info("Total price after applying voucher: {}", dto.getTotalPrice());
	                                return Mono.just(totalPrice);
	                            });
	                    }
	                    else {
	                        return Mono.just(dto.getTotalPrice());
	                    }
	                })
	                .flatMap(totalPrice -> {
	                    if (dto.getTotalPrice() <= 0) {
	                        return Mono.error(new RuntimeException("Total price is invalid"));
	                    }
	                    log.info("Total price: {}", dto.getTotalPrice());
	                    return orderCreateRequestMap.fastPut(dto.getOrderId(), dto);
	                })
	                .flatMap(x -> Mono.just(String.format("https://qr.sepay.vn/img?acc=107872989482&bank=VietinBank&des=SEVQR+%s&amount=%d", dto.getOrderId(),dto.getTotalPrice())))
	            )
	        .switchIfEmpty(Mono.error(new IllegalArgumentException("Order request is invalid")));
	}
// nhớ bổ sung thêm phương thức giảm số lượng sản phẩm sau khi thanh toán thành công
	@Override
	public Mono<Void> insertOrderDetail(Mono<OrderRequestDto> orderRequest) {
		// TODO Auto-generated method stub
		TransactionalOperator transactionalOperator = TransactionalOperator.create(transactionManager);
		Mono<Address> addressMono = orderRequest.map(dto -> dto.getDeliveryAddress())
				.map(this.addressMapper::fromAddressRequestDto)
				.map(address -> {
					address.setAddressId(UUID.randomUUID().toString());
					address.setNew(true);
					return address;
				})
				.doOnNext(address -> log.info("Address: {}", address))
				.flatMap(this.addressRepository::save);

//		 "addressId, createdAt, estimatedDeliveryTime, orderState, state, stateObject, updatedAt"
		Mono<Order> orderMono = orderRequest.map(this.orderMapper::fromOrderRequestDto)
				.zipWith(addressMono, (order, address) -> {
					order.setAddressId(address.getAddressId());
					order.setEstimatedDeliveryTime(LocalDateTime.now().plusDays(3));
					order.setOrderState(OrderState.PENDING);
					order.setStateObject(new PendingState());
					order.setNew(true);
					log.info("Order orderMono: {}", order);
					log.info("Address orderMono: {}", address);
					return order;
				}).flatMap(orderRepository::save);

		Flux<OrderDetail> orderDetailFlux = orderRequest.zipWith(orderMono, (dto, order) -> {
			// Trả về một cặp [dto, order] để sử dụng orderId và orderDetails
			return new Object[] { dto, order };
		}).flatMapMany(pair -> {
			OrderRequestDto dto = (OrderRequestDto) pair[0];
			Order order = (Order) pair[1];
			return Flux.fromIterable(dto.getOrderDetails()).map(orderDetailMapper::fromOrderDetailRequestDto)
					.map(orderDetail -> {
						orderDetail.setOrderId(order.getOrderId()); // Gán orderId từ Order
						return orderDetail;
					})
					.flatMap(orderDetail -> productClient.getProductById(orderDetail.getProductId())
							.switchIfEmpty(Mono
									.error(new RuntimeException("Product not found: " + orderDetail.getProductId())))
							.map(product -> {
								orderDetail.setPrice(product.getPrice() * orderDetail.getQuantity());
								return orderDetail;
							}))
					.flatMap(orderDetailRepository::save); // Lưu từng OrderDetail
		});
		return transactionalOperator.transactional(orderDetailFlux.then() // Chuyển Flux thành Mono<Void>
		);

	}

	
	@RabbitListener(queues = RabbitMQConfig.ORDER_QUEUE)
	public void paymentSuccess(String orderId) {
		// Xử lý đơn hàng ở đây
		insertOrderDetail(orderCreateRequestMap.get(orderId))
		.then(orderCreateRequestMap.fastRemove(orderId)).subscribe();
		
		log.info("Order with ID {} has been processed successfully.", orderId);
		
	}

	@Override
	public Mono<Long> getCountOrder() {
		// TODO Auto-generated method stub
		return orderRepository.count()
				.switchIfEmpty(Mono.error(new RuntimeException("Error counting orders")));
	}
}
