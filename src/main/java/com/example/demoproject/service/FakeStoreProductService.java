package com.example.demoproject.service;

import com.example.demoproject.model.Product;

import java.util.List;

public class FakeStoreProductService implements ProductService{

    @Override
    public Product getSingleProduct(long productId) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }
}
