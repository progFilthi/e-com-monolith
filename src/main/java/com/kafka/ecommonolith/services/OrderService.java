package com.kafka.ecommonolith.services;

import com.kafka.ecommonolith.DTOs.OrderRequest;
import com.kafka.ecommonolith.DTOs.OrderResponse;
import com.kafka.ecommonolith.mappers.OrderMapper;
import com.kafka.ecommonolith.repositories.OrderRepository;
import com.kafka.ecommonolith.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;

    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;


    /*
    *CREATE, READ, UPDATE, DELETE
    * */

    public OrderResponse createOrder(OrderRequest request){

        //if product exists place order or throw error.
        var product = productRepository.findById(request.productId()).orElseThrow(
                ()-> new IllegalArgumentException("Product is missing product.")
        );

        //Calculate the total price using the unit price
        BigDecimal unitPrice = product.getPrice();

        BigDecimal totalPrice = unitPrice.multiply(BigDecimal.valueOf(request.quantity()));

        //Convert dto to entity
        var order = orderMapper.toEntity(request, totalPrice);

        //Save the entity to db
        var savedOrder = orderRepository.save(order);

        //Return the response to the client.
        return orderMapper.toResponse(savedOrder);

    }

    public Page<OrderResponse> getAllOrders(Pageable pageable){

        var orders = orderRepository.findAll(pageable);

        return orders.map(orderMapper::toResponse);
    }

    public OrderResponse updateOrder(UUID orderId, OrderRequest request){

        //Check for the existence of the order and the product using their ids
        var order = orderRepository.findById(orderId).orElseThrow(
                ()-> new IllegalArgumentException("Order does not exist.")
        );

        var product = productRepository.findById(request.productId()).orElseThrow(
                ()-> new IllegalArgumentException("Product does not exist.")
        );

        //Calculate the total price
        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(order.getQuantity()));

        order.setQuantity(request.quantity());
        order.setTotalPrice(totalPrice);

        var savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);

    }

    public void deleteOrder(UUID orderId){

        var order = orderRepository.findById(orderId).orElseThrow(
                ()-> new IllegalArgumentException("Order does not exist.")
        );

        orderRepository.delete(order);

    }

}
