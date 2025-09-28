package com.example.demoproject.service;

import com.example.demoproject.model.Product;

import java.util.List;

public interface ProductService {

//    private Map<String, String> mp= new TreeMap<>();
    Product getSingleProduct(long productId);
    List<Product> getAllProducts();
    Product createProduct(Product product);

}
