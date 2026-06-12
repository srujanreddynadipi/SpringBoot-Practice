package com.example.ecommerce.service;

import com.example.ecommerce.dto.request.CreateOrderRequest;
import com.example.ecommerce.dto.request.OrderItemRequest;
import com.example.ecommerce.dto.response.OrderResponse;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.event.OrderPlacedEvent;
import com.example.ecommerce.event.producer.OrderEventProducer;
import com.example.ecommerce.exception.BusinessException;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.mapper.OrderMapper;
import com.example.ecommerce.repository.OrderItemRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    private final OrderMapper orderMapper;

    private final OrderEventProducer producer;

    //<------------------ create order ----------------------->
    @Override
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {

        User user =
                userRepository.findById(
                                request.getUserId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User not found"));

        Order order = Order.builder()
                .orderDate(LocalDateTime.now())
                .user(user)
                .build();

        Order savedOrder =
                orderRepository.save(order);

        List<OrderItem> orderItems =
                new ArrayList<>();

        double totalAmount = 0;

        for (OrderItemRequest itemRequest :
                request.getItems()) {

            Product product =
                    productRepository.findById(
                                    itemRequest.getProductId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Product not found"));

            if (product.getStock()
                    < itemRequest.getQuantity()) {

                throw new BusinessException(
                        "Insufficient stock for "
                                + product.getName());
            }

            product.setStock(
                    product.getStock()
                            - itemRequest.getQuantity());

            productRepository.save(product);

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(savedOrder)
                            .product(product)
                            .quantity(
                                    itemRequest.getQuantity())
                            .build();

            orderItems.add(orderItem);

            totalAmount +=
                    product.getPrice()
                            * itemRequest.getQuantity();
        }

        orderItemRepository.saveAll(orderItems);

        savedOrder.setItems(orderItems);

        OrderPlacedEvent event =
                OrderPlacedEvent.builder()
                        .orderId(savedOrder.getId())
                        .userId(user.getId())
                        .totalAmount(totalAmount)
                        .build();

        //<------------------ kafka event called ----------------------->

        producer.publishOrderPlacedEvent(
                event);

        return orderMapper.toResponse(
                savedOrder);
    }

    //<------------------ get order ----------------------->
    @Override
    public OrderResponse getOrder(
            Long id) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Order not found"));

        List<OrderItem> items =
                orderItemRepository.findByOrderId(
                        id);

        order.setItems(items);

        return orderMapper.toResponse(
                order);
    }
}