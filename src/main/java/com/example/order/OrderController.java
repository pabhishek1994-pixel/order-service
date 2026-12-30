package com.example.order;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class OrderController {

    @GetMapping("/orders/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "order-service");
    }

    @GetMapping("/orders/{id}")
    public Map<String, Object> getOrder(@PathVariable long id) {
        return Map.of(
            "orderId", id,
            "item", "Laptop",
            "quantity", 1,
            "status", "CREATED"
        );
    }
}
