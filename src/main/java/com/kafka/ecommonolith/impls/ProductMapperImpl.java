package com.kafka.ecommonolith.impls;

import com.kafka.ecommonolith.DTOs.ProductRequestDTO;
import com.kafka.ecommonolith.DTOs.ProductResponseDTO;
import com.kafka.ecommonolith.entities.Product;
import com.kafka.ecommonolith.mappers.ProductMapper;
import org.springframework.stereotype.Component;

@Component
public class ProductMapperImpl implements ProductMapper {
    @Override
    public Product toEntity(ProductRequestDTO request) {
        return Product.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .build();
    }

    @Override
    public ProductResponseDTO toResponse(Product product) {
        return new ProductResponseDTO(
                product.getProductId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    @Override
    public void updateFromDTO(Product product, ProductRequestDTO request) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
    }
}
