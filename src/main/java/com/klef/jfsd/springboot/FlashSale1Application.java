package com.klef.jfsd.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FlashSale1Application {

    public static void main(String[] args) {
        SpringApplication.run(FlashSale1Application.class, args);
        
        System.out.println("Project is running....");
    }
}