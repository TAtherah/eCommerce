package com.exequt.eCommerce.cart.service;

import com.exequt.eCommerce.cart.dto.ItemRequest;
import com.exequt.eCommerce.cart.model.Cart;

public interface CartService {
	Cart createCart();
	Cart addItem(Long cartId, ItemRequest request);
	Cart getCart(Long cartId);

}
