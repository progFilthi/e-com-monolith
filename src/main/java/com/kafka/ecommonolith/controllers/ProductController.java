package com.kafka.ecommonolith.controllers;

import com.kafka.ecommonolith.DTOs.ProductRequestDTO;
import com.kafka.ecommonolith.DTOs.ProductResponseDTO;
import com.kafka.ecommonolith.services.ProductService;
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
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO request){
        ProductResponseDTO response = productService.createProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    };

    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(@PageableDefault(size = 5, sort = "createdAt",
            direction = Sort.Direction.DESC) Pageable pageable){
        var response = productService.getAllProducts(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    };

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable UUID productId,
                                                            @Valid @RequestBody ProductRequestDTO request){

        var response = productService.updateProduct(productId, request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    };

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID productId){

        productService.deleteProduct(productId);

        return ResponseEntity.noContent().build();
    };



}
