package com.example.ecommerce.service;

import com.example.ecommerce.dto.request.CreateOrderRequest;
import com.example.ecommerce.dto.response.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(
            CreateOrderRequest request);

    OrderResponse getOrder(Long id);
}