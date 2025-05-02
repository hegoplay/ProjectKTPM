package fit.edu.se.mapper;

import org.mapstruct.Mapper;

import fit.edu.se.dto.order.OrderRequestDto;
import fit.edu.se.model.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
	
	Order fromOrderRequestDto(OrderRequestDto orderRequestDto);
}
