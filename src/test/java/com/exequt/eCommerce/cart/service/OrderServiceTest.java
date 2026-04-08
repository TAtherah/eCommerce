package com.exequt.eCommerce.cart.service;

import com.exequt.eCommerce.cart.enums.OrderStatus;
import com.exequt.eCommerce.cart.model.Order;
import com.exequt.eCommerce.cart.model.OrderStateMachine;
import com.exequt.eCommerce.cart.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderServiceImpl orderService;
    private CartService mockCartService;

    @BeforeEach
    void setup() {
    	// create a mock CartService
        mockCartService = Mockito.mock(CartService.class);
        OrderStateMachine stateMachine = new OrderStateMachine();

        // inject mocks into OrderServiceImpl
        orderService = new OrderServiceImpl(mockCartService, stateMachine);
    }

    @Test
    void testTransitionOrderChangesStatus() {
        Order order = new Order();
        order.setId(1L);

        orderService.transitionOrder(order, OrderStatus.PENDING_PAYMENT);
        assertEquals(OrderStatus.PENDING_PAYMENT, order.getStatus());

        orderService.transitionOrder(order, OrderStatus.PAID);
        assertEquals(OrderStatus.PAID, order.getStatus());

        // Invalid transition should throw exception
        Exception exception = assertThrows(RuntimeException.class, () ->
                orderService.transitionOrder(order, OrderStatus.PENDING_PAYMENT)
        );
        assertTrue(exception.getMessage().contains("Invalid state transition"));
    }

}
