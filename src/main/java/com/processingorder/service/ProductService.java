package com.processingorder.service;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.processingorder.model.Product;

@Service
public class ProductService {
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public ProductService() {
        products.put("PROD1", new Product("PROD1", "Widget", 19.99, "Gadgets", Arrays.asList("new", "sale")));
        products.put("PROD2", new Product("PROD2", "Gizmo", 29.99, "Gadgets", Arrays.asList("popular")));
    }

    public Product getProductById(String productId) {
        return products.get(productId);
    }
}
