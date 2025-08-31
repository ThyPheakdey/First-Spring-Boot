package com.example.spring001.model.service;

import com.example.spring001.model.Product;
import com.example.spring001.model.dto.CreateProductDto;
import com.example.spring001.model.dto.UpdateProductDto;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product addNewProduct(CreateProductDto createProductDto);
    Product updateProductById(Integer id, UpdateProductDto updateProductDto);
}