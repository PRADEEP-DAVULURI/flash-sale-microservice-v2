package com.klef.jfsd.springboot.kafka;

import com.klef.jfsd.springboot.dto.OrderEvent;
import com.klef.jfsd.springboot.entity.OrderRecord;
import com.klef.jfsd.springboot.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    private final OrderRepository orderRepository;

    public OrderEventListener(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @KafkaListener(topics = "order-events", groupId = "flashsale-group")
    public void handleOrder(OrderEvent event) {
        System.out.println(">>> Kafka received: " + event);
        
        // Save the order to the database
        OrderRecord record = new OrderRecord(event.getProductId(), event.getQuantity(), event.getStatus());
        orderRepository.save(record);
        
        System.out.println(">>> Order saved to database with ID: " + record.getId());
    }
}