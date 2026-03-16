package com.klu.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.entity.Product;
import com.klu.repository.ProductRepository;
@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductRepository repo;
    // Add product
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }
    // Find by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }
    // Filter by price range
    @GetMapping("/filter")
    public List<Product> getByPriceRange(@RequestParam double min,
                                         @RequestParam double max) {
        return repo.findByPriceBetween(min, max);
    }
    // Sort by price
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return repo.getProductsSortedByPrice();
    }
    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return repo.getExpensiveProducts(price);
    }
}