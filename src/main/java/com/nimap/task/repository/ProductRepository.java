package com.nimap.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimap.task.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
	
}