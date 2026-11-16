package com.klef.jfsd.springboot.controller;

import com.klef.jfsd.springboot.entity.Product;
import com.klef.jfsd.springboot.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @PostMapping("/order")
    public ResponseEntity<String> order(
            @RequestParam Long productId,
            @RequestParam int qty) {

        try {
            productService.placeOrder(productId, qty);
            return ResponseEntity.ok("Order placed");

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body("Failed: " + e.getMessage());
        }
    }
}