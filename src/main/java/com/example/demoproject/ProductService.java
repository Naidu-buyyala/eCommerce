package com.example.demoproject;

import com.example.demoproject.model.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductService {
    public static void main(String[] args) {
        Product p=new Product();
//        p.
        SpringApplication.run(ProductService.class, args);
    }
}
