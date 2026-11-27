package com.klef.jfsd.springboot.controller;

import com.klef.jfsd.springboot.entity.OrderRecord;
import com.klef.jfsd.springboot.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public ResponseEntity<List<OrderRecord>> getAllOrders() {
        return ResponseEntity.ok(orderRepository.findAll());
    }
}