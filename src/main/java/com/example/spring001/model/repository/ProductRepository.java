package com.example.spring001.model.repository;

import com.example.spring001.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 * <p>This interface is used to create a product repository</p>
 */
@Repository
public interface ProductRepository
        extends JpaRepository<Product, Integer> {
    Product findProductById(Integer id);
}