package com.example.demoproject.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Product {
    private long id;
    private String title;
    private String  description;
    private double price;
    private String imgurl;
    private String category;


}
