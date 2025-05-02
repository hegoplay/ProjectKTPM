package fit.edu.se.repo;

import java.time.LocalDateTime;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import fit.edu.se.model.Order;
import reactor.core.publisher.Mono;

public interface OrderRepository extends R2dbcRepository<Order, String> {
//	Mono<Long> countByCreateAtBetween(LocalDateTime start, LocalDateTime end);
}
