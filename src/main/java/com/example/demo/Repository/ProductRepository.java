package com.example.demo.Repository;

import com.example.demo.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByAvailableTrue();
    List<Product> findByAvailableTrueAndCategoryIgnoreCase(String category);
    List<Product> findByAvailableTrueAndProductNameContainingIgnoreCase(String keyword);
}
