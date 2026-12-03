package com.kafka.ecommonolith.DTOs;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderRequest(
        UUID productId,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
) {
}
