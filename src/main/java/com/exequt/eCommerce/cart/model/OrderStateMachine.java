package com.exequt.eCommerce.cart.model;

import org.springframework.stereotype.Component;

import com.exequt.eCommerce.cart.enums.OrderStatus;

/**
 * Component to control setting the Order Status
 */
@Component
public class OrderStateMachine {
	
	/**
	 * Determines whether an order can transition from one status to another.
	 *
	 * <p>This method defines the allowed state transitions in the order lifecycle:
	 * <ul>
	 *     <li>CREATED or PAYMENT_FAILED >> can only transition to PENDING_PAYMENT</li>
	 *     <li>PENDING_PAYMENT >> can transition to either PAID or PAYMENT_FAILED</li>
	 *     <li>PAID >> final state; cannot transition to any other status</li>
	 *     <li>Any other status >> no valid transitions (returns false)</li>
	 * </ul>
	 *
	 * @param order to be changed
	 * @param newStatus the desired new status to transition to
	 * @return true if the transition is allowed according to the rules above; false otherwise
	 */
	
	public void transitionOrder(Order order, OrderStatus newStatus) {
        synchronized (order) { // lock per order
            if (!isValidTransition(order.getStatus(), newStatus)) {
                throw new IllegalStateException(
                    "Invalid state transition: " + order.getStatus() + " >> " + newStatus
                );
            }
            order.setStatus(newStatus);
        }
    }

	private boolean isValidTransition(OrderStatus from, OrderStatus to) {
	    return switch (from) {
	        case CREATED, PAYMENT_FAILED -> to == OrderStatus.PENDING_PAYMENT ;
	        case PENDING_PAYMENT -> to == OrderStatus.PAID || to == OrderStatus.PAYMENT_FAILED;
	        case PAID -> false; // final state
	        default -> false;
	    };
	}
}
