package com.example.spring001.model.service;

import com.example.spring001.model.Product;
import com.example.spring001.model.dto.CreateProductDto;
import com.example.spring001.model.dto.UpdateProductDto;
import com.example.spring001.model.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addNewProduct(CreateProductDto createProductDto) {
        Product product = new Product();
        product.setProductName(createProductDto.productName());
        product.setDescription(createProductDto.description());
        product.setThumbnail(createProductDto.thumbnail());
        product.setCreatedDate(Date.valueOf(LocalDate.now()));
        product.setExpireDate(createProductDto.expireDate());
        // save product to database
        return  productRepository.save(product);
    }

    @Override
    public Product updateProductById(Integer id, UpdateProductDto updateProductDto) {
        Product product = productRepository.findProductById(id);
        if (product==null){
            throw new RuntimeException("Product is not Found");
        }
        product.setProductName(updateProductDto.productName());
        product.setDescription(updateProductDto.description());
        product.setCreatedDate(updateProductDto.createdDate());
        product.setExpireDate(updateProductDto.expireDate());
        product.setThumbnail(updateProductDto.thumbnail());
        return productRepository.save(product);
    }
}