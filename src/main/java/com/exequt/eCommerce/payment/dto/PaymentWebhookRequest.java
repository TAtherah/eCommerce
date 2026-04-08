package com.exequt.eCommerce.payment.dto;

import java.util.UUID;

import com.exequt.eCommerce.payment.enums.PaymentStatus;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentWebhookRequest {
	private UUID paymentId;
    private PaymentStatus status;

}
