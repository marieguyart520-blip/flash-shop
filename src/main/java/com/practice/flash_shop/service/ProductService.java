package com.practice.flash_shop.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.practice.flash_shop.model.Product;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "球鞋", 2500, 10));
        products.add(new Product(2L, "T袖", 590, 30));
    }

    public List<Product> getAllproducts() {
        return products;
    }

}
