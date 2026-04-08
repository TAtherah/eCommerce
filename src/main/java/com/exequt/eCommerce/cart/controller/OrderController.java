package com.exequt.eCommerce.cart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exequt.eCommerce.cart.model.Order;
import com.exequt.eCommerce.cart.service.OrderService;
import com.exequt.eCommerce.payment.model.Payment;
import com.exequt.eCommerce.payment.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class OrderController {

	private final OrderService orderService;

	private final PaymentService paymentService;

	@PostMapping("/carts/{cartId}/checkout")
	public Order checkout(@PathVariable Long cartId) {
		return orderService.checkout(cartId);
	}

	@PostMapping("/orders/{orderId}/payment/start")
	public ResponseEntity<Payment> startPayment(@PathVariable Long orderId) {
		Payment attempt = paymentService.startPayment(orderId);
		return ResponseEntity.ok(attempt);
	}

}
