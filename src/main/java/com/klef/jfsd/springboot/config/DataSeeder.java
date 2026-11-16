package com.klef.jfsd.springboot.config;

import com.klef.jfsd.springboot.entity.Product; 
import com.klef.jfsd.springboot.repository.ProductRepository; // Fixed import
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataSeeder {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void seed() {
        if (productRepository.count() == 0) {
            productRepository.save(new Product("iPhone 15", new BigDecimal("999.00"), 10));
            productRepository.save(new Product("AirPods Pro", new BigDecimal("249.00"), 50));
            System.out.println(">>> Seeded products via @PostConstruct");
        }
    }
}