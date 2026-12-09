package com.example.orderservice.services.impl;

import com.example.orderservice.clients.ProductClient;
import com.example.orderservice.dto.req.OrderRequestDTO;
import com.example.orderservice.dto.res.OrderResponseDTO;
import com.example.orderservice.dto.res.ProductRes;
import com.example.orderservice.entities.Order;
import com.example.orderservice.exceptions.QuantityNotEnoughException;
import com.example.orderservice.exceptions.ResourceNotFoundException;
import com.example.orderservice.repositories.OrderRepository;
import com.example.orderservice.services.OrderService;
import com.example.orderservice.utils.mappers.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductClient productClient;

    @Override
    @Transactional
    public OrderResponseDTO create(OrderRequestDTO request) {

        ProductRes product = productClient.findById(request.getProductId());

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new QuantityNotEnoughException("Stock Quantity Not Enough");
        }
        Order order = orderMapper.toOrder(request);
        order.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        Order savedOrder = orderRepository.save(order);

        return orderMapper.toOrderResponseDTO(savedOrder);
    }

    @Override
    public OrderResponseDTO getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id: " + id
                        )
                );
        return orderMapper.toOrderResponseDTO(order);
    }
}
