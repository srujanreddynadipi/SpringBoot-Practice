package com.example.ecommerce.controller;

import com.example.ecommerce.dto.request.CreateOrderRequest;
import com.example.ecommerce.dto.response.OrderResponse;
import com.example.ecommerce.service.OrderService;
import com.example.ecommerce.wrapper.ApiResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>>
    createOrder(
            @RequestBody
            CreateOrderRequest request) {

        OrderResponse response =
                service.createOrder(request);

        return ResponseEntity.status(
                        HttpStatus.CREATED)
                .body(
                        ApiResponse
                                .<OrderResponse>builder()
                                .success(true)
                                .message(
                                        "Order created")
                                .data(response)
                                .build()
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>>
    getOrder(
            @PathVariable Long id) {

        OrderResponse response =
                service.getOrder(id);

        return ResponseEntity.ok(
                ApiResponse
                        .<OrderResponse>builder()
                        .success(true)
                        .message(
                                "Order fetched")
                        .data(response)
                        .build()
        );
    }
}