package com.example.productservice.services.impl;

import com.example.productservice.dto.req.ProductRequestDTO;
import com.example.productservice.dto.res.ProductResponseDTO;
import com.example.productservice.entities.Product;
import com.example.productservice.exceptions.ResourceNotFoundException;
import com.example.productservice.repositories.ProductRepository;
import com.example.productservice.services.ProductService;
import com.example.productservice.utils.mappers.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {

        Product product = productMapper.toProduct(request);
        Product savedProduct = productRepository.save(product);
        return productMapper.toProductResponse(savedProduct);
    }

    @Override
    public ProductResponseDTO getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        return productMapper.toProductResponse(product);
    }

    @Override
    public List<ProductResponseDTO> getAll() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(productMapper::toProductResponse)
                .toList();
    }
}
