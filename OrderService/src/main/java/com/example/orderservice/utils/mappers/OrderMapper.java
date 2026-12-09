package com.example.orderservice.utils.mappers;

import com.example.orderservice.constants.OrderStatus;
import com.example.orderservice.dto.req.OrderRequestDTO;
import com.example.orderservice.dto.res.OrderResponseDTO;
import com.example.orderservice.entities.Order;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDTO toOrderResponseDTO(Order order);

    @Mapping(target="orderStatus", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    Order toOrder(OrderRequestDTO orderRequestDTO);

    @AfterMapping
    default void afterMapping(@MappingTarget Order order, OrderRequestDTO orderRequestDTO) {
        order.setOrderStatus(OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());
    }
}
