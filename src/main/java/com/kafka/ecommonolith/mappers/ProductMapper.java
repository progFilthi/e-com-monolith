package com.kafka.ecommonolith.mappers;

import com.kafka.ecommonolith.DTOs.ProductRequestDTO;
import com.kafka.ecommonolith.DTOs.ProductResponseDTO;
import com.kafka.ecommonolith.entities.Product;

public interface ProductMapper {

    //DTO to entity
    Product toEntity(ProductRequestDTO request);

    //entity to DTO
    ProductResponseDTO toResponse(Product product);

    //updating uses the dto
    void updateFromDTO(Product product, ProductRequestDTO request);
}
