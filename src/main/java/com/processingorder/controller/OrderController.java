package com.processingorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.processingorder.model.Order;
import com.processingorder.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        Order enrichedOrder = orderService.enrichAndSaveOrder(order);
        return ResponseEntity.ok(enrichedOrder);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable String orderId) {
        Order order = orderService.getEnrichedOrder(orderId);
        if (order == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> filterOrders(@RequestParam(required = false) String customerId,
                                                    @RequestParam(required = false) String productId) {
        if (customerId != null) {
            return ResponseEntity.ok(orderService.getOrdersByCustomerId(customerId));
        } else if (productId != null) {
            return ResponseEntity.ok(orderService.getOrdersByProductId(productId));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
