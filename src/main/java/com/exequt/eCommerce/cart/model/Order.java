package com.exequt.eCommerce.cart.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.exequt.eCommerce.cart.enums.OrderStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order {
    private Long id;
    private Long cartId;
    private OrderStatus status; // CREATED, PAID, SHIPPED, etc.
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;
    private UUID ActivePaymentId;
    
    /**
     * Status default value is CREATED
     */
    public Order() {
    	status = OrderStatus.CREATED;
    }
    
    //package access so the status is changed only from OrderStateMachine
    void setStatus(OrderStatus status) {
        this.status = status;
    }
}
