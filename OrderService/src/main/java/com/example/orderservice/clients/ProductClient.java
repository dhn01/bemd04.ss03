package com.example.orderservice.clients;

import com.example.orderservice.dto.res.ProductRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ProductService",
        path = "/api/v1/products"
)
public interface ProductClient {

    @GetMapping("/{id}")
    ProductRes findById(@PathVariable Long id);
}
