package com.exequt.eCommerce.cart.service.impl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.exequt.eCommerce.cart.enums.CartStatus;
import com.exequt.eCommerce.cart.enums.OrderStatus;
import com.exequt.eCommerce.cart.model.Cart;
import com.exequt.eCommerce.cart.model.Order;
import com.exequt.eCommerce.cart.model.OrderStateMachine;
import com.exequt.eCommerce.cart.service.CartService;
import com.exequt.eCommerce.cart.service.OrderService;
import com.exequt.eCommerce.common.exception.CartException;

/**
 * Order operations
 */
@Service
public class OrderServiceImpl implements OrderService {
	
	//a collection for Orders (to be cache or database later)
	private final Map<Long, Order> orders = new HashMap<>();
	
	//simple counter for order ID
    private long nextOrderId = 1L;
	
	private final CartService cartService;
	
	private final OrderStateMachine stateMachine;
	
	public OrderServiceImpl(CartService cartService, OrderStateMachine stateMachine) {
		super();
		this.cartService = cartService;
		this.stateMachine = stateMachine;
	}

	@Override
	public Order checkout(Long cartId) {
	    Cart cart = cartService.getCart(cartId);
	    
	    synchronized (cart) {

		    if (cart.getStatus() == CartStatus.CHECKED_OUT) {
		    	throw new CartException("Cart already checked out");
		    }
		    cart.setStatus(CartStatus.CHECKED_OUT);
	
		    // create order
		    Order order = new Order();
		    order.setId(nextOrderId++);
		    order.setCartId(cart.getId());		    
		    order.setTotalPrice(cart.getTotalPrice());
		    order.setCreatedAt(LocalDateTime.now());
		    
		    orders.put(order.getId(), order);

		    return order;
	    }
	}
	
	@Override
	public Order getOrder(Long orderId) {
		return orders.get(orderId);
		
	}
	

	@Override
    public void transitionOrder(Order order, OrderStatus newStatus) {
        synchronized (order) { // lock per order
        	stateMachine.transitionOrder(order, newStatus);
        }
    }

}
