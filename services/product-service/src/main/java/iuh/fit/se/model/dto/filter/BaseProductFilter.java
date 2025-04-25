package iuh.fit.se.model.dto.filter;

import org.springframework.data.mongodb.core.query.Query;

public class BaseProductFilter implements ProductFilter {
	@Override
    public Query applyFilter(Query query) {
        return query;
        
    }
}