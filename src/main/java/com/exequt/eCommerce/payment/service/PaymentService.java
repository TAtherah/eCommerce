package com.exequt.eCommerce.payment.service;

import java.util.UUID;

import com.exequt.eCommerce.payment.enums.PaymentStatus;
import com.exequt.eCommerce.payment.model.Payment;

public interface PaymentService {
	Payment startPayment(Long orderId);
	void handleWebhook(UUID paymentId, PaymentStatus status);
	Payment getPayment(UUID paymentId);

}
