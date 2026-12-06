package com.example.orderservice.services;

import com.example.orderservice.dto.req.OrderRequestDTO;
import com.example.orderservice.dto.res.OrderResponseDTO;

public interface OrderService {

    OrderResponseDTO create(OrderRequestDTO request);

    OrderResponseDTO getById(Long id);
}
