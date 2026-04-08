package com.exequt.eCommerce.cart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exequt.eCommerce.cart.dto.ItemRequest;
import com.exequt.eCommerce.cart.model.Cart;
import com.exequt.eCommerce.cart.service.CartService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/carts")
@RequiredArgsConstructor
public class CartController {
	
	private final CartService cartService;

	@PostMapping
	public Cart createCart() {
		return cartService.createCart();
		
	}
	
	@PostMapping("/{cartId}/items")
	public Cart addItem(@PathVariable Long cartId, @RequestBody ItemRequest request) {
		return cartService.addItem(cartId, request);
	}
	
	

}
