package com.example.ecommerce.mapper;

import com.example.ecommerce.dto.response.OrderItemResponse;
import com.example.ecommerce.dto.response.OrderResponse;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(
            target = "orderId",
            source = "id")
    @Mapping(
            target = "customerName",
            source = "user.name")
    OrderResponse toResponse(Order order);

    @Mapping(
            target = "productName",
            source = "product.name")
    @Mapping(
            target = "price",
            source = "product.price")
    OrderItemResponse toResponse(
            OrderItem item);
}