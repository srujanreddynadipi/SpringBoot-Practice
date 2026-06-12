package com.example.ecommerce.event.producer;

import com.example.ecommerce.event.OrderPlacedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {

    private final KafkaTemplate<
            String,
            OrderPlacedEvent> kafkaTemplate;

    public void publishOrderPlacedEvent(
            OrderPlacedEvent event) {

        log.info(
                "Publishing order event {}",
                event.getOrderId());

        kafkaTemplate.send(
                "order-events",
                event);
    }
}