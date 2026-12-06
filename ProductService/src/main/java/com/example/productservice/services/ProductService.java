package com.example.productservice.services;

import com.example.productservice.dto.req.ProductRequestDTO;
import com.example.productservice.dto.res.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO create(ProductRequestDTO request);

    ProductResponseDTO getById(Long id);

    List<ProductResponseDTO> getAll();
}
