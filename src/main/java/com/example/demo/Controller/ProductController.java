package com.example.demo.Controller;

import com.example.demo.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping({"/products", "/categories", "/health", "/skincare", "/personal-care", "/hair", "/mom-baby", "/makeup", "/fragrance", "/online-pharmacy"})
    public String products(@RequestParam(required = false) String category,
                           @RequestParam(required = false) String keyword,
                           Model model) {
        model.addAttribute("products", productService.getProducts(category, keyword));
        model.addAttribute("selectedCategory", category == null ? "All" : category);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        return "ProductCatalog";
    }

    @GetMapping("/products/{productId}")
    public String productDetails(@PathVariable Long productId, Model model) {
        model.addAttribute("product", productService.getProduct(productId));
        return "ProductDetails";
    }
}
