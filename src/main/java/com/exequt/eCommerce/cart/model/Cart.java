package com.exequt.eCommerce.cart.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.exequt.eCommerce.cart.enums.CartStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cart {
	private Long id;
	private CartStatus status; // ACTIVE, CHECKED_OUT
	private List<CartItem> items;
	private BigDecimal totalPrice;
	private LocalDateTime createdAt;
}
