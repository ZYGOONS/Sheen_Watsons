package com.example.demo;

import com.example.demo.Model.Product;
import com.example.demo.Repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ProductDataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public ProductDataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        productRepository.saveAll(List.of(
                new Product("Vitamin C 500mg Tablets 100s", "HealthPlus Demo", "Health", new BigDecimal("349.00"), 70,
                        "Daily vitamin supplement demo item for health and wellness shopping.",
                        "https://images.unsplash.com/photo-1587854692152-cbe660dbde88?auto=format&fit=crop&w=900&q=80", true, false, "Member Deal"),
                new Product("Gentle Facial Cleanser 150ml", "SkinLab Demo", "Skincare", new BigDecimal("279.00"), 55,
                        "Mild everyday cleanser demo product for skincare category browsing.",
                        "https://images.unsplash.com/photo-1556228578-8c89e6adf883?auto=format&fit=crop&w=900&q=80", true, false, "Best Seller"),
                new Product("Hydrating Sunscreen SPF50 50ml", "SunCare Demo", "Skincare", new BigDecimal("399.00"), 40,
                        "Lightweight sunscreen demo item for daily protection routines.",
                        "https://images.unsplash.com/photo-1556228720-195a672e8a03?auto=format&fit=crop&w=900&q=80", true, false, "Online Only"),
                new Product("Antibacterial Hand Wash 500ml", "FreshCare Demo", "Personal Care", new BigDecimal("159.00"), 90,
                        "Personal care demo item for household hygiene essentials.",
                        "https://images.unsplash.com/photo-1584305574647-0cc949a2bb9f?auto=format&fit=crop&w=900&q=80", true, false, "Buy More Save More"),
                new Product("Repair Shampoo 400ml", "HairGlow Demo", "Hair", new BigDecimal("249.00"), 65,
                        "Hair care demo item for dry and damaged hair routines.",
                        "https://images.unsplash.com/photo-1631729371254-42c2892f0e6e?auto=format&fit=crop&w=900&q=80", true, false, "New Arrival"),
                new Product("Baby Gentle Lotion 200ml", "BabySoft Demo", "Mom & Baby", new BigDecimal("229.00"), 35,
                        "Mom and baby demo product for gentle moisturizing care.",
                        "https://images.unsplash.com/photo-1515488042361-ee00e0ddd4e4?auto=format&fit=crop&w=900&q=80", true, false, "Gentle Care"),
                new Product("Matte Lip Tint", "BeautyPop Demo", "Makeup", new BigDecimal("189.00"), 80,
                        "Beauty demo item for makeup catalog and cart testing.",
                        "https://images.unsplash.com/photo-1596462502278-27bfdc403348?auto=format&fit=crop&w=900&q=80", true, false, "Hot Pick"),
                new Product("Fresh Cologne Spray 100ml", "FreshMist Demo", "Fragrance", new BigDecimal("199.00"), 45,
                        "Affordable fragrance demo item for daily use.",
                        "https://images.unsplash.com/photo-1541643600914-78b084683601?auto=format&fit=crop&w=900&q=80", true, false, "Fresh Deal"),
                new Product("Men's Cooling Body Wash 500ml", "MenCare Demo", "Men", new BigDecimal("299.00"), 50,
                        "Men's personal care demo item for shower essentials.",
                        "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=900&q=80", true, false, "Top Rated"),
                new Product("Paracetamol 500mg Tablet Pack", "MediDemo", "Online Pharmacy", new BigDecimal("75.00"), 120,
                        "Online pharmacy demo medicine item. Use prescription flag for pharmacy workflow testing only.",
                        "https://images.unsplash.com/photo-1471864190281-a93a3070b6de?auto=format&fit=crop&w=900&q=80", true, false, "Pharmacy"),
                new Product("Prescription Antibiotic Demo", "RxDemo", "Online Pharmacy", new BigDecimal("520.00"), 20,
                        "Prescription-required demo product for showing pharmacy warning labels. This is not medical advice.",
                        "https://images.unsplash.com/photo-1576602976047-174e57a47881?auto=format&fit=crop&w=900&q=80", true, true, "Prescription Required"),
                new Product("Digital Thermometer", "CareTools Demo", "Health", new BigDecimal("299.00"), 33,
                        "Health device demo item for basic wellness monitoring.",
                        "https://images.unsplash.com/photo-1583324113626-70df0f4deaab?auto=format&fit=crop&w=900&q=80", true, false, "Health Essential")
        ));
    }
}
