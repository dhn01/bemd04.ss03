package com.example.productservice.utils.mappers;

import com.example.productservice.dto.req.ProductRequestDTO;
import com.example.productservice.dto.res.ProductResponseDTO;
import com.example.productservice.entities.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toProductResponse(Product product);

    Product toProduct(ProductRequestDTO productRequestDTO);
}
