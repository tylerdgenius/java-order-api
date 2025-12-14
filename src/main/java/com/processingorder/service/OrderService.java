package com.processingorder.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.processingorder.model.Customer;
import com.processingorder.model.Order;
import com.processingorder.model.Product;
import com.processingorder.repository.OrderRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private ProductService productService;

    @Transactional
    public Order enrichAndSaveOrder(Order order) {
        Customer customer = customerService.getCustomerById(order.getCustomerId());
        List<Product> products = order.getProductIds().stream()
                .map(productService::getProductById)
                .collect(Collectors.toList());
        order.setCustomer(customer);
        order.setProducts(products);
        return orderRepository.save(order);
    }

    @Cacheable("orders")
    public Order getEnrichedOrder(String orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return null;
        Customer customer = customerService.getCustomerById(order.getCustomerId());
        List<Product> products = order.getProductIds().stream()
                .map(productService::getProductById)
                .collect(Collectors.toList());
        order.setCustomer(customer);
        order.setProducts(products);
        return order;
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId)
            .stream()
            .map(order -> {
                Customer customer = customerService.getCustomerById(order.getCustomerId());
                List<Product> products = order.getProductIds().stream()
                        .map(productService::getProductById)
                        .collect(Collectors.toList());
                order.setCustomer(customer);
                order.setProducts(products);
                return order;
            })
            .collect(Collectors.toList());
    }

    public List<Order> getOrdersByProductId(String productId) {
        return orderRepository.findByProductIdsContaining(productId)
            .stream()
            .map(order -> {
                Customer customer = customerService.getCustomerById(order.getCustomerId());
                List<Product> products = order.getProductIds().stream()
                        .map(productService::getProductById)
                        .collect(Collectors.toList());
                order.setCustomer(customer);
                order.setProducts(products);
                return order;
            })
            .collect(Collectors.toList());
    }
}
