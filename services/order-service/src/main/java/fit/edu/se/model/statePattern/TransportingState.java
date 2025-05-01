package fit.edu.se.model.statePattern;

import fit.edu.se.model.Order;
import fit.edu.se.model.OrderState;

public class TransportingState implements State{

	@Override
	public void handleSuccess(Order order) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void handleFailure(Order order) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public OrderState getState() {
		// TODO Auto-generated method stub
		return OrderState.TRANSPORTING;
	}




}
