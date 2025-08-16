package com.example.demo1;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class InventoryService {
    
    // In-memory storage (like a simple database)
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;
    
    // Constructor - add some sample data
    public InventoryService() {
        addSampleData();
    }
    
    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }
    
    // Add a new product
    public Product addProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }
    
    // Find product by ID
    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    // Update product
    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(updatedProduct.getName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity());
            product.setCategory(updatedProduct.getCategory());
        }
        return product;
    }
    
    // Delete product
    public boolean deleteProduct(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }
    
    // Add stock to a product
    public Product addStock(Long id, int quantity) {
        Product product = getProductById(id);
        if (product != null) {
            product.setQuantity(product.getQuantity() + quantity);
        }
        return product;
    }
    
    // Remove stock from a product
    public Product removeStock(Long id, int quantity) {
        Product product = getProductById(id);
        if (product != null && product.getQuantity() >= quantity) {
            product.setQuantity(product.getQuantity() - quantity);
        }
        return product;
    }
    
    // Add some sample data
    private void addSampleData() {
        products.add(new Product(nextId++, "Laptop", "Gaming Laptop", 999.99, 10, "Electronics"));
        products.add(new Product(nextId++, "Mouse", "Wireless Mouse", 29.99, 50, "Electronics"));
        products.add(new Product(nextId++, "Notebook", "Spiral Notebook", 3.99, 100, "Stationery"));
    }
}