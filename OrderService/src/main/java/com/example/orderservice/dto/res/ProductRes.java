package com.example.orderservice.dto.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRes {
    private Long id;

    private String name;

    private BigDecimal price;

    private Integer stockQuantity;
}
