package com.exequt.eCommerce.cart.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItem {
	private Long id;
	private Long productId;
	private Integer quantity;
	private BigDecimal price; // price per unit
}
