package com.kafka.ecommonolith.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequestDTO(

        @NotBlank(message = "Product name is required.")
        String name,

        @Size(max = 500)
        String description,

        @NotNull(message = "Price is required.")
        @PositiveOrZero(message = "Price should not be negative.")
        BigDecimal price
) {
}
