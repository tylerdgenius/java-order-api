package com.processingorder.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.processingorder.model.Customer;

@Service
public class CustomerService {
    private final Map<String, Customer> customers = new ConcurrentHashMap<>();

    public CustomerService() {
        customers.put("CUST1", new Customer("CUST1", "Alice Smith", "123 Main St", "12345", "USA"));
        customers.put("CUST2", new Customer("CUST2", "Bob Jones", "456 Elm St", "67890", "USA"));
    }

    public Customer getCustomerById(String customerId) {
        return customers.get(customerId);
    }
}
