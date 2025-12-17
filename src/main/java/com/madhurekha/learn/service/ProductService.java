package com.madhurekha.learn.service;

import java.util.List;

import com.madhurekha.learn.model.Product;

public interface ProductService {
    //CURD
    Product createProduct(Product product);
    List<Product> getAllProducts();
    Product updateProductById(Long id,Product product);
    void deleteUserById(Long id);

    
} 