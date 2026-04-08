package com.exequt.eCommerce.cart.service;

import com.exequt.eCommerce.cart.enums.OrderStatus;
import com.exequt.eCommerce.cart.model.Order;

public interface OrderService {
	Order checkout(Long cartId);
	Order getOrder(Long orderId);
	void transitionOrder(Order order, OrderStatus newStatus);

}
