package iuh.fit.se.repoImpl;

import org.springframework.stereotype.Repository;

import iuh.fit.se.model.Product;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;

@Slf4j
@AllArgsConstructor
@Repository
public class ProductRepositoryImpl implements iuh.fit.se.repo.ProductRepository {

	private final DynamoDbTable<Product> productTable;
	
	@Override
	public void saveProdcut(iuh.fit.se.model.Product sanPham) {
		log.info("Creating products with id: {}", sanPham.getId());
		try {
			productTable.putItem(sanPham);
			log.debug("Successfully created call with id: {}", sanPham.getId());
		} catch (Exception e) {
			log.error("Error creating products with id {}: {}", sanPham.getId(), e.getMessage());
			throw new RuntimeException("Failed to create call", e);
		}
	}

}
