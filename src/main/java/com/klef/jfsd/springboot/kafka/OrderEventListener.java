package com.klef.jfsd.springboot.kafka;

import com.klef.jfsd.springboot.dto.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @KafkaListener(topics = "order-events", groupId = "flashsale-group")
    public void handleOrder(OrderEvent event) {
        System.out.println(">>> Kafka received: " + event);
        // Simulate downstream order persistence / notification
    }
}