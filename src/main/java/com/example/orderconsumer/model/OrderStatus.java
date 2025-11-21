package com.example.orderconsumer.model;

public enum OrderStatus {
    PENDING,
    VALIDATING,
    VALIDATED,
    ENRICHING,
    ENRICHED,
    APPLYING_RULES,
    PROCESSED,
    COMPLETING,
    COMPLETED,
    FAILED,
    RATE_LIMITED
}