package com.example.orderconsumer.controller;

import com.example.orderconsumer.model.OrderEntity;
import com.example.orderconsumer.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/consumer")
@RequiredArgsConstructor
@Slf4j
public class ConsumerController {

    private final OrderService orderService;

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Order Consumer Service");
        health.put("totalOrders", orderService.getTotalOrdersCount()); // Исправлено
        return health;
    }

    @GetMapping("/orders")
    public Map<String, Object> getOrders() {
        Map<String, Object> response = new HashMap<>();
        response.put("total", orderService.getTotalOrdersCount()); // Исправлено
        response.put("orders", orderService.getAllOrders());
        return response;
    }

    @GetMapping("/orders/latest")
    public List<OrderEntity> getLatestOrders() {
        return orderService.getLatestOrders(10);
    }

    @DeleteMapping("/orders")
    public Map<String, String> deleteAllOrders() {
        orderService.deleteAllOrders();
        log.warn("All orders were deleted from database via API");
        return Map.of("message", "All orders have been deleted successfully");
    }
}