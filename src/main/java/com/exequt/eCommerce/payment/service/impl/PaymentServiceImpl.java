package com.exequt.eCommerce.payment.service.impl;

import org.springframework.stereotype.Service;

import com.exequt.eCommerce.cart.enums.OrderStatus;
import com.exequt.eCommerce.cart.model.Order;
import com.exequt.eCommerce.cart.service.OrderService;
import com.exequt.eCommerce.common.exception.PaymentException;
import com.exequt.eCommerce.payment.enums.PaymentStatus;
import com.exequt.eCommerce.payment.mock.MockPaymentProvider;
import com.exequt.eCommerce.payment.model.Payment;
import com.exequt.eCommerce.payment.service.PaymentService;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final OrderService orderService;
    
    private final MockPaymentProvider mockPaymentProvider;

    // In-memory store for simplicity
    private final Map<UUID, Payment> payments = new ConcurrentHashMap<>();

    public PaymentServiceImpl(OrderService orderService, MockPaymentProvider mockPaymentProvider) {
        this.orderService = orderService;
		this.mockPaymentProvider = mockPaymentProvider;
    }

    /**
     * Start a payment attempt
     */
    @Override
    public Payment startPayment(Long orderId) {
        Order order = orderService.getOrder(orderId);

        // Prevent duplicate active payments
        if (order.getActivePaymentId() != null) {
            throw new PaymentException("Payment already in progress");
        }
        double amount = order.getTotalPrice().doubleValue();

        UUID paymentId = mockPaymentProvider.startPayment(orderId, amount);
        Payment attempt = new Payment(paymentId, orderId, amount, PaymentStatus.PENDING);

        payments.put(paymentId, attempt);
        
        order.setActivePaymentId(paymentId);

        // Update order
        orderService.transitionOrder(order, OrderStatus.PENDING_PAYMENT);

        return attempt;
    }

    /**
     * Process webhook (idempotent)
     */
    @Override
    public void handleWebhook(UUID paymentId, PaymentStatus status) {
        Payment attempt = payments.get(paymentId);
        if (attempt == null ) throw new PaymentException("Payment not found"); // unknown payment

        if (attempt.getStatus() == status) throw new PaymentException("Wrong status");; // duplicate webhook

        // Update order based on payment result
        OrderStatus newOrderStatus = switch (status) {
            case CONFIRMED -> OrderStatus.PAID;
            case FAILED -> OrderStatus.PAYMENT_FAILED;
            default -> throw new IllegalArgumentException("Invalid payment status");
        };
        
        Order order = orderService.getOrder(attempt.getOrderId());
        synchronized (order) {
        
	        if (!paymentId.equals(order.getActivePaymentId())) {
	        	throw new PaymentException("Please restart payment");
	        }
	
	        orderService.transitionOrder(order, newOrderStatus);
	        attempt.setStatus(status); // update status after order is updated
	        
	        order.setActivePaymentId(null); // clear active payment 
        }
    }

    /**
     * Get PaymentAttempt by ID
     */
    @Override
    public Payment getPayment(UUID paymentId) {
        return payments.get(paymentId);
    }
}