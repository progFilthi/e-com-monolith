package com.kafka.ecommonolith.mappers;

import com.kafka.ecommonolith.DTOs.OrderRequest;
import com.kafka.ecommonolith.DTOs.OrderResponse;
import com.kafka.ecommonolith.entities.Order;

import java.math.BigDecimal;

public interface OrderMapper {

    /*
    * Convert DTO to entity
    * */
    Order toEntity(OrderRequest request, BigDecimal totalPrice);

    /*
    * Convert Entity to DTO
    * */
    OrderResponse toResponse(Order order);

    /*
    * Update order from DTO
    * */
    void updateFromDTO(Order order, OrderRequest request);
}
