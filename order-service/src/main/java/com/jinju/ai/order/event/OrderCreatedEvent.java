package com.jinju.ai.order.event;

import java.math.BigDecimal;
import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonFormat;

public record OrderCreatedEvent(
        Long orderId,
        Long userId,
        String product,
        int quantity,
        BigDecimal amount,
        @JsonFormat(shape = JsonFormat.Shape.STRING) Instant createdAt) {
}