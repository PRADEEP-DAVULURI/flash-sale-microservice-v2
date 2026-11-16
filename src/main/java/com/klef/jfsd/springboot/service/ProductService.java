package com.klef.jfsd.springboot.service;

// FIXED: Added the full paths to the imports
import com.klef.jfsd.springboot.dto.OrderEvent;
import com.klef.jfsd.springboot.entity.Product;
import com.klef.jfsd.springboot.repository.ProductRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public ProductService(ProductRepository productRepository,
                          KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.productRepository = productRepository;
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

        int rows = productRepository.deductStock(productId, qty);

        if (rows == 0) {
            throw new RuntimeException("Out of stock or product not found");
        }

        OrderEvent event = new OrderEvent(productId, qty, "PLACED");

        kafkaTemplate.send("order-events", String.valueOf(productId), event);

        return true;
    }
}