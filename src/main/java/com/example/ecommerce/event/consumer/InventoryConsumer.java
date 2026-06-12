package com.example.ecommerce.event.consumer;

import com.example.ecommerce.event.OrderPlacedEvent;

import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "inventory-group"
    )
    public void consume(
            OrderPlacedEvent event) {

        log.info(
                "Inventory Consumer received order {}",
                event.getOrderId());

        /*
         * reduce stock
         */
    }
}