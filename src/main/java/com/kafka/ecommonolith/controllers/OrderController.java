package com.kafka.ecommonolith.controllers;

import com.kafka.ecommonolith.DTOs.OrderRequest;
import com.kafka.ecommonolith.DTOs.OrderResponse;
import com.kafka.ecommonolith.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /*
    * Create, Read, Update, Delete orders
    * */

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request){
        var response = orderService.createOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<OrderResponse>> getAllOrders(
            @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC, size = 5)
                                                                Pageable pageable){
        var response = orderService.getAllOrders(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponse> updateOrder(@PathVariable UUID orderId,
                                                     @Valid @RequestBody OrderRequest request){
        var response = orderService.updateOrder(orderId, request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID orderId){

        orderService.deleteOrder(orderId);

        return ResponseEntity.noContent().build();
    }
}
