package com.example.orderconsumer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   
    @Column(unique = true, nullable = false)
    private String orderId;
   
    @Column(nullable = false)
    private String userId;
   
    @Column(nullable = false)
    private String bookId;
   
    private String bookTitle;
   
    @Column(nullable = false)
    private String email;
   
    @Column(nullable = false)
    private Double price;
   
    private Double originalPrice;
    private Double discountApplied;
   
    @Column(nullable = false)
    private String status;
   
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
   
    private String errorMessage;
    private Integer retryCount;
    private String userType;
   
    @Column(nullable = false)
    private String kafkaTopic; // Из какого топика пришло
   
    @Column(nullable = false)
    private LocalDateTime receivedAt; // Когда получено
}