package com.kafka.ecommonolith.DTOs;

import com.kafka.ecommonolith.entities.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        UUID productId,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        OrderStatus orderStatus,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
