package com.processingorder.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.processingorder.model.Order;
import com.processingorder.repository.OrderRepository;

class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CustomerService customerService;
    @Mock
    private ProductService productService;
    @InjectMocks
    private OrderService orderService;

    public OrderServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testEnrichAndSaveOrder() {
        Order order = new Order();
        order.setOrderId("ORD1");
        order.setCustomerId("CUST1");
        order.setProductIds(Arrays.asList("PROD1"));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        Order saved = orderService.enrichAndSaveOrder(order);
        assertNotNull(saved);
        assertEquals("ORD1", saved.getOrderId());
    }

    @Test
    void testGetEnrichedOrderNotFound() {
        when(orderRepository.findById("ORDX")).thenReturn(Optional.empty());
        Order order = orderService.getEnrichedOrder("ORDX");
        assertNull(order);
    }
}
