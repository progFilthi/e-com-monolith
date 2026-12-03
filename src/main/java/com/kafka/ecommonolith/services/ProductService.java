package com.kafka.ecommonolith.services;

import com.kafka.ecommonolith.DTOs.ProductRequestDTO;
import com.kafka.ecommonolith.DTOs.ProductResponseDTO;
import com.kafka.ecommonolith.entities.Product;
import com.kafka.ecommonolith.mappers.ProductMapper;
import com.kafka.ecommonolith.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponseDTO createProduct(ProductRequestDTO request){

        //check if exists: - to weed out duplicates:
        if(productRepository.findByName(request.name()).isPresent()){
            throw new IllegalArgumentException("Product with that name already exists.");
        }

        //Convert DTO to Entity
        Product product = productMapper.toEntity(request);

        //Saving the entity to the DB
        Product savedProduct = productRepository.save(product);

        //Returning the Entity as a response DTO to the client
        return productMapper.toResponse(savedProduct);
    }


    public Page<ProductResponseDTO> getAllProducts(Pageable pageable){

        Page<Product> products = productRepository.findAll(pageable);

        return products.map(productMapper::toResponse);
    }


    public ProductResponseDTO updateProduct(UUID productId, ProductRequestDTO request){


        //Check if the product exists or else throw an error.
        var product = productRepository.findById(productId).orElseThrow(
                ()-> new IllegalArgumentException("Product with that id does not exist")
        );

        // update the product using the DTO
        productMapper.updateFromDTO(product, request);

        //Save the updated product to DB
        Product savedUpdatedProduct = productRepository.save(product);

        //Return the updated response to the client.
        return productMapper.toResponse(savedUpdatedProduct);
    }

    public void deleteProduct(UUID productId){
        var product = productRepository.findById(productId).orElseThrow(
                ()-> new IllegalArgumentException("Product with that id does not exist.")
        );

        productRepository.delete(product);
    }

}
