package com.example.orderconsumer.service;

import com.example.orderconsumer.model.OrderEntity;
import com.example.orderconsumer.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;

    public long getTotalOrdersCount() {
        return orderRepository.count();
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<OrderEntity> getLatestOrders(int limit) {
        return orderRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getReceivedAt().compareTo(a.getReceivedAt()))
                .limit(limit)
                .toList();
    }

    @Transactional
    public void deleteAllOrders() {
        long count = orderRepository.count();
        if (count > 0) {
            orderRepository.deleteAll();
        }
    }
}