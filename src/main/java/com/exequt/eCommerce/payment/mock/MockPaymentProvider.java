package com.exequt.eCommerce.payment.mock;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.exequt.eCommerce.payment.dto.PaymentWebhookRequest;
import com.exequt.eCommerce.payment.enums.PaymentStatus;

import java.util.UUID;

@Component
public class MockPaymentProvider {
	private final RestTemplate restTemplate = new RestTemplate();

	private static final String WEBHOOK_URL = "http://localhost:8080/payments/webhook";

	/**
	 * Simulate starting a payment (returns paymentId)
	 */
	public UUID startPayment(Long orderId, double amount) {
		UUID paymentId = UUID.randomUUID();

		System.out.println("MockProvider: Payment started for order " + orderId + ", paymentId=" + paymentId);

		return paymentId;
	}

	/**
	 * Simulate successful payment
	 */
	public void triggerSuccess(UUID paymentId) {
		callWebhook(paymentId, PaymentStatus.CONFIRMED);
	}

	/**
	 * Simulate failed payment
	 */
	public void triggerFailure(UUID paymentId) {
		callWebhook(paymentId, PaymentStatus.FAILED);
	}

	private void callWebhook(UUID paymentId, PaymentStatus status) {
		PaymentWebhookRequest request = new PaymentWebhookRequest();
        request.setPaymentId(paymentId);
        request.setStatus(status);

        restTemplate.postForObject(WEBHOOK_URL, request, String.class);
	}

}
