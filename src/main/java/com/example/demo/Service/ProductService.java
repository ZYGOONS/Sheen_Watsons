package com.example.demo.Service;

import com.example.demo.Model.Product;
import com.example.demo.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts(String category, String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return productRepository.findByAvailableTrueAndProductNameContainingIgnoreCase(keyword.trim());
        }

        if (category != null && !category.trim().isEmpty()) {
            return productRepository.findByAvailableTrueAndCategoryIgnoreCase(category.trim());
        }

        return productRepository.findByAvailableTrue();
    }

    public Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found."));
    }

    public List<Product> getFeaturedProducts() {
        List<Product> products = productRepository.findByAvailableTrue();
        if (products.size() > 4) {
            return products.subList(0, 4);
        }
        return products;
    }
}
