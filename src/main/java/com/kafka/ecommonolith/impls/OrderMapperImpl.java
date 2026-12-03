package com.kafka.ecommonolith.impls;


import com.kafka.ecommonolith.DTOs.OrderRequest;
import com.kafka.ecommonolith.DTOs.OrderResponse;
import com.kafka.ecommonolith.entities.Order;
import com.kafka.ecommonolith.mappers.OrderMapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public Order toEntity(OrderRequest request, BigDecimal totalPrice) {
        return Order.builder()
                .productId(request.productId())
                .quantity(request.quantity())
                .unitPrice(request.unitPrice())
                .totalPrice(request.totalPrice())
                .build();
    }

    @Override
    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getOrderId(),
                order.getProductId(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalPrice(),
                order.getOrderStatus(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }

    @Override
    public void updateFromDTO(Order order, OrderRequest request) {
        order.setQuantity(request.quantity());
    }
}
