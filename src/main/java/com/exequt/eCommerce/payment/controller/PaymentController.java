package com.exequt.eCommerce.payment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exequt.eCommerce.payment.dto.PaymentWebhookRequest;
import com.exequt.eCommerce.payment.enums.PaymentStatus;
import com.exequt.eCommerce.payment.model.Payment;
import com.exequt.eCommerce.payment.service.PaymentService;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	private final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	@PostMapping("/webhook")
	public ResponseEntity<String> webhook(@RequestBody PaymentWebhookRequest request) {
		paymentService.handleWebhook(request.getPaymentId(), request.getStatus());
		return ResponseEntity.ok("Webhook processed");
	}

	@GetMapping("/{paymentId}")
	public ResponseEntity<Payment> getPayment(@PathVariable UUID paymentId) {
		Payment attempt = paymentService.getPayment(paymentId);
		return attempt != null ? ResponseEntity.ok(attempt) : ResponseEntity.notFound().build();
	}
}
