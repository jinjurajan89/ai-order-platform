package com.jinju.ai.order.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotNull Long userId,
        @NotBlank String product,
        @Min(1) int quantity,
        @NotNull @Positive BigDecimal amount) {
}