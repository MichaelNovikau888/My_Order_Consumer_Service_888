package com.example.orderconsumer.listener;

import com.example.orderconsumer.model.Order;
import com.example.orderconsumer.model.OrderEntity;
import com.example.orderconsumer.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderKafkaListener {

    private final OrderRepository orderRepository;

    @KafkaListener(topics = "orders.input", groupId = "order-consumer-group")
    public void handleInputOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.input", ack);
    }

    @KafkaListener(topics = "orders.validated", groupId = "order-consumer-group")
    public void handleValidatedOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.validated", ack);
    }

    @KafkaListener(topics = "orders.enriched", groupId = "order-consumer-group")
    public void handleEnrichedOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.enriched", ack);
    }

    @KafkaListener(topics = "orders.processed", groupId = "order-consumer-group")
    public void handleProcessedOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.processed", ack);
    }

    @KafkaListener(topics = "orders.completed", groupId = "order-consumer-group")
    public void handleCompletedOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.completed", ack);
    }

    @KafkaListener(topics = "orders.failed", groupId = "order-consumer-group")
    public void handleFailedOrder(ConsumerRecord<String, Order> record, Acknowledgment ack) {
        saveOrder(record, "orders.failed", ack);
    }

    private void saveOrder(ConsumerRecord<String, Order> record, String topic, Acknowledgment ack) {
        try {
            Order order = record.value();
            log.info("📥 Received order from {}: {}", topic, order.getOrderId());

            OrderEntity entity = OrderEntity.builder()
                    .orderId(order.getOrderId())
                    .userId(order.getUserId())
                    .bookId(order.getBookId())
                    .bookTitle(order.getBookTitle())
                    .email(order.getEmail())
                    .price(order.getPrice())
                    .originalPrice(order.getOriginalPrice())
                    .discountApplied(order.getDiscountApplied())
                    .status(order.getStatus())
                    .createdAt(order.getCreatedAt())
                    .updatedAt(order.getUpdatedAt())
                    .errorMessage(order.getErrorMessage())
                    .retryCount(order.getRetryCount())
                    .userType(order.getUserType())
                    .kafkaTopic(topic)
                    .receivedAt(LocalDateTime.now())
                    .build();

            orderRepository.save(entity);
            log.info("✅ Order saved to PostgreSQL: {} from {}", order.getOrderId(), topic);

            ack.acknowledge();
        } catch (Exception e) {
            log.error("❌ Error saving order: {}", e.getMessage(), e);
            ack.acknowledge(); // Acknowledge anyway to avoid infinite retry
        }
    }
}