package iuh.fit.se.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import iuh.fit.se.model.Product;

public interface ProductRepository extends ReactiveMongoRepository<Product, String>{
//	void save(Product sanPham);
//	Optional<Product> findById(String id);
//	void deleteById(String id);
//	void update(Product sanPham);
//	boolean existsById(String id);
	
}
