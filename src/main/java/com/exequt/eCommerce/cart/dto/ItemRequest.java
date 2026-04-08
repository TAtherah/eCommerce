package com.exequt.eCommerce.cart.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemRequest {
	Long productId;
    Integer quantity;
    BigDecimal price;

}
