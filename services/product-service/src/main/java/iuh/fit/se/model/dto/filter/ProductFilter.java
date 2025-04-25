package iuh.fit.se.model.dto.filter;

import org.springframework.data.mongodb.core.query.Query;

public interface ProductFilter {
	Query applyFilter(Query query);
}