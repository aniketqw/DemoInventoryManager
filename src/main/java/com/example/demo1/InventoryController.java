package com.example.demo1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    
    @Autowired
    private InventoryService inventoryService;
    
    // Home page
    @GetMapping("/")
    public String home() {
        return "🏪 Welcome to Simple Cloud Inventory Management System! " +
               "Available endpoints: /api/inventory/products, /api/inventory/products/{id}";
    }
    
    // Get all products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return inventoryService.getAllProducts();
    }
    
    // Get product by ID
    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Long id) {
        return inventoryService.getProductById(id);
    }
    
    // Add new product
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return inventoryService.addProduct(product);
    }
    
    // Update product
    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return inventoryService.updateProduct(id, product);
    }
    
    // Delete product
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Long id) {
        boolean deleted = inventoryService.deleteProduct(id);
        return deleted ? "Product deleted successfully" : "Product not found";
    }
    
    // Add stock
    @PostMapping("/products/{id}/add-stock")
    public Product addStock(@PathVariable Long id, @RequestParam int quantity) {
        return inventoryService.addStock(id, quantity);
    }
    
    // Remove stock
    @PostMapping("/products/{id}/remove-stock")
    public Product removeStock(@PathVariable Long id, @RequestParam int quantity) {
        return inventoryService.removeStock(id, quantity);
    }
}