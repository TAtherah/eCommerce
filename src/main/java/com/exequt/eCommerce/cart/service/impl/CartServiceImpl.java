package com.exequt.eCommerce.cart.service.impl;

import org.springframework.stereotype.Service;

import com.exequt.eCommerce.cart.dto.ItemRequest;
import com.exequt.eCommerce.cart.enums.CartStatus;
import com.exequt.eCommerce.cart.model.Cart;
import com.exequt.eCommerce.cart.model.CartItem;
import com.exequt.eCommerce.cart.service.CartService;
import com.exequt.eCommerce.common.exception.CartException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Cart Operations
 */
@Service
public class CartServiceImpl implements CartService{

    private final Map<Long, Cart> carts = new HashMap<>();
    private long nextCartId = 1L;
    private long nextItemId = 1;

    @Override
    public Cart createCart() {
        Cart cart = new Cart();
        cart.setId(nextCartId++);
        cart.setStatus(CartStatus.ACTIVE);
        cart.setItems(new ArrayList<>());
        cart.setTotalPrice(BigDecimal.ZERO);
        cart.setCreatedAt(LocalDateTime.now());

        carts.put(cart.getId(), cart);
        return cart;
    }

    @Override
    public Cart addItem(Long cartId, ItemRequest request) {
        Cart cart = carts.get(cartId);
        if (cart == null) throw new CartException("Cart not found");

        if (cart.getStatus() == CartStatus.CHECKED_OUT) {
            throw new CartException("Cart is locked after checkout");
        }

        CartItem item = new CartItem();
        item.setId(nextItemId++);
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());
        item.setPrice(request.getPrice());

        cart.getItems().add(item);

        // Recalculate total price
        BigDecimal total = cart.getItems().stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotalPrice(total);
        return cart;
    }

    @Override
    public Cart getCart(Long cartId) {
        Cart cart = carts.get(cartId);
        if (cart == null) throw new CartException("Cart not found");
        return cart;
    }
}
