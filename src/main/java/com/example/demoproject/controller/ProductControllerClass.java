package com.example.demoproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ProductControllerClass {

//    post /product
//    request body
//    private ProductService productService;


    @PostMapping("/products")
    public void createProduct(){
// whenever someone is doing a post request on plz execute this

    }

    @GetMapping("/products/{id}")
    public void getProduct(@PathVariable("id") String productName){
        //// whenever someone is doing a get request on plz execute this
    }

    @GetMapping("/products")
    public void getAllProducts(){
    }

}
