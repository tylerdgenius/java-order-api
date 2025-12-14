package com.processingorder.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.processingorder.model.Order;
import com.processingorder.service.OrderService;

class OrderControllerTest {
    @Mock
    private OrderService orderService;
    @InjectMocks
    private OrderController orderController;

    public OrderControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrder() throws Exception {
        Order order = new Order();
        order.setOrderId("ORD1");
        order.setCustomerId("CUST1");
        order.setProductIds(Arrays.asList("PROD1"));
        order.setTimestamp(Instant.now());
        when(orderService.enrichAndSaveOrder(any(Order.class))).thenReturn(order);
        ResponseEntity<Order> response = orderController.createOrder(order);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("ORD1", response.getBody().getOrderId());
    }

    @Test
    void testGetOrderNotFound() {
        when(orderService.getEnrichedOrder("ORDX")).thenReturn(null);
        ResponseEntity<Order> response = orderController.getOrder("ORDX");
        assertEquals(404, response.getStatusCodeValue());
    }
}
