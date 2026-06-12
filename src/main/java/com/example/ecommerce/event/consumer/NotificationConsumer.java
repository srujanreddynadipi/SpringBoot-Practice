package com.example.ecommerce.event.consumer;

import com.example.ecommerce.event.OrderPlacedEvent;

import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )
    public void consume(
            OrderPlacedEvent event) {

        log.info(
                "Sending email for order {}",
                event.getOrderId());
    }
}