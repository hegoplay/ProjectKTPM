package fit.edu.se.repo;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import fit.edu.se.model.OrderDetail;

public interface OrderDetailRepository extends R2dbcRepository<OrderDetail, String> {
}
