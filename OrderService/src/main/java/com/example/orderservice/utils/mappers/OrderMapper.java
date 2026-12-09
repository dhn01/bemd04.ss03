package com.example.orderservice.utils.mappers;

import com.example.orderservice.constants.OrderStatus;
import com.example.orderservice.dto.req.OrderRequestDTO;
import com.example.orderservice.dto.res.OrderResponseDTO;
import com.example.orderservice.entities.Order;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDTO toOrderResponseDTO(Order order);

    @Mapping(target="orderStatus", ignore = true)
    @Mapping(target = "id", ignore = true)
    Order toOrder(OrderRequestDTO orderRequestDTO);

    @AfterMapping
    default void afterMapping(@MappingTarget Order order) {
        order.setOrderStatus(OrderStatus.PENDING);
    }
}
