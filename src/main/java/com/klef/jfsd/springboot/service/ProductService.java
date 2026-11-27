package com.klef.jfsd.springboot.service;

import com.klef.jfsd.springboot.dto.OrderEvent;
import com.klef.jfsd.springboot.entity.OrderRecord;
import com.klef.jfsd.springboot.entity.Product;
import com.klef.jfsd.springboot.repository.OrderRepository;
import com.klef.jfsd.springboot.repository.ProductRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public ProductService(ProductRepository productRepository,
                          OrderRepository orderRepository,
                          KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Cacheable(value = "product", key = "#id")
    public Product getProduct(Long id) {
        System.out.println(">>> DB hit for product " + id);
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    @Transactional
    @CacheEvict(value = "product", key = "#productId")
    public boolean placeOrder(Long productId, int qty) {
        
        // 1. STOP THE METHOD IF QTY IS INVALID
        if (qty <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        // 2. DEDUCT STOCK
        int rows = productRepository.deductStock(productId, qty);
        if (rows == 0) {
            throw new RuntimeException("Out of stock or product not found");
        }

        // 3. SAVE DIRECTLY TO DATABASE
        OrderRecord record = new OrderRecord(productId, qty, "PLACED");
        orderRepository.save(record);
        System.out.println(">>> Order saved directly to DB with ID: " + record.getId());

        // 4. SEND TO KAFKA
        OrderEvent event = new OrderEvent(productId, qty, "PLACED");
        kafkaTemplate.send("order-events", String.valueOf(productId), event);

        return true;
    }
}