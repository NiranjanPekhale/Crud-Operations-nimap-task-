package com.nimap.task.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nimap.task.entity.Product;

import java.util.Optional;

public interface ProductService {
	
	
    Product createProduct(Product product);
    
    Page<Product> getAllProducts(Pageable pageable);
    
    Optional<Product> getProductById(Long id);
    
    Product updateProduct(Long id, Product updatedProduct);
    
    void deleteProduct(Long id);
    
    
}