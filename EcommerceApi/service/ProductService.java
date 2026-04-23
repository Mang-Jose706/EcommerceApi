package com.ws101.Cardeno.Gabito.EcommerceApi.service;

import com.ws101.Cardeno.Gabito.EcommerceApi.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * ProductService manages product data in memory without database access.
 * Handles CRUD operations and filtering for e-commerce products.
 */
@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private long nextId = 1;

    public ProductService() {
        initializeSampleData();
    }

    /**
     * Initialize the service with 10+ sample products aligned with frontend
     */
    private void initializeSampleData() {
        // Uniforms
        products.add(new Product(nextId++, "Type-A Uniform", 
            "Standard school Type-A uniform with premium fabric and comfortable fit. Perfect for daily school attendance.", 
            new BigDecimal("1050.00"), "Uniforms", 45, 
            ""));
        
        products.add(new Product(nextId++, "Type-B Uniform", 
            "Alternative school Type-B uniform with modern design and durable material. Great for special occasions.", 
            new BigDecimal("550.00"), "Uniforms", 52, 
            ""));
        
        products.add(new Product(nextId++, "Polo Shirt", 
            "Professional polo shirt suitable for formal events and casual gatherings. Classic and versatile design.", 
            new BigDecimal("650.00"), "Uniforms", 38, 
            ""));
        
        // PE Uniforms
        products.add(new Product(nextId++, "Type-A PE Uniform", 
            "Comfortable PE uniform for physical education classes. Breathable fabric designed for active wear.", 
            new BigDecimal("850.00"), "PE Uniforms", 60, 
            ""));
        
        products.add(new Product(nextId++, "Type-B PE Uniform", 
            "Lightweight PE uniform for sports activities. Made with moisture-wicking material for comfortable wear.", 
            new BigDecimal("450.00"), "PE Uniforms", 72, 
            ""));
        
        // Accessories
        products.add(new Product(nextId++, "ID Lace", 
            "Standard ID lace for displaying school identification. Essential accessory for all students.", 
            new BigDecimal("100.00"), "Accessories", 150, 
            ""));
        
        products.add(new Product(nextId++, "ID Lace - White", 
            "White-colored ID lace variant for displaying school identification. Clean and professional appearance.", 
            new BigDecimal("120.00"), "Accessories", 130, 
            ""));
        
        products.add(new Product(nextId++, "School Tie", 
            "Official school tie with striped pattern. Perfect accessory to complete your uniform look.", 
            new BigDecimal("250.00"), "Accessories", 80, 
            ""));
        
        // Additional variants to reach 10+ products
        products.add(new Product(nextId++, "Type-A Uniform - Navy", 
            "Type-A uniform in navy blue variant. Premium quality with reinforced stitching for durability.", 
            new BigDecimal("1080.00"), "Uniforms", 35, 
            ""));
        
        products.add(new Product(nextId++, "ID Lace - Black", 
            "Black-colored ID lace for school identification. Sleek design complements any uniform.", 
            new BigDecimal("110.00"), "Accessories", 120, 
            ""));
        
        products.add(new Product(nextId++, "Polo Shirt - White", 
            "White polo shirt variant for versatile styling. High-quality fabric with comfortable fit.", 
            new BigDecimal("675.00"), "Uniforms", 40, 
            ""));
        
        // Set timestamps for all initial products
        products.forEach(product -> {
            if (product.getCreatedAt() == null) {
                product.setCreatedAt(LocalDateTime.now());
                product.setUpdatedAt(LocalDateTime.now());
            }
        });
    }

    /**
     * Get all products
     * @return List of all products
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    /**
     * Find a product by ID
     * @param id Product ID
     * @return Optional containing the product if found
     */
    public Optional<Product> getProductById(Long id) {
        return products.stream()
            .filter(product -> product.getId().equals(id))
            .findFirst();
    }

    /**
     * Create a new product
     * @param product Product to create (ID will be assigned automatically)
     * @return The created product with assigned ID
     */
    public Product createProduct(Product product) {
        product.setId(nextId++);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        products.add(product);
        return product;
    }

    /**
     * Update an existing product
     * @param id Product ID to update
     * @param productDetails Updated product details
     * @return Optional containing the updated product if found
     */
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return getProductById(id).map(product -> {
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setCategory(productDetails.getCategory());
            product.setStockQuantity(productDetails.getStockQuantity());
            product.setImageUrl(productDetails.getImageUrl());
            product.setUpdatedAt(LocalDateTime.now());
            return product;
        });
    }

    /**
     * Delete a product by ID
     * @param id Product ID to delete
     * @return true if product was deleted, false if not found
     */
    public boolean deleteProduct(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }

    /**
     * Filter products by category
     * @param category Category name
     * @return List of products in the specified category
     */
    public List<Product> filterByCategory(String category) {
        return products.stream()
            .filter(product -> product.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    /**
     * Filter products by price range
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of products within the price range
     */
    public List<Product> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return products.stream()
            .filter(product -> product.getPrice().compareTo(minPrice) >= 0 
                && product.getPrice().compareTo(maxPrice) <= 0)
            .collect(Collectors.toList());
    }

    /**
     * Filter products by name (substring search)
     * @param name Name or partial name to search for
     * @return List of products matching the name
     */
    public List<Product> filterByName(String name) {
        return products.stream()
            .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());
    }

    /**
     * Filter products by stock availability
     * @return List of products that are in stock
     */
    public List<Product> getInStockProducts() {
        return products.stream()
            .filter(product -> product.getStockQuantity() > 0)
            .collect(Collectors.toList());
    }

    /**
     * Search products by multiple criteria
     * @param category Category to filter by (can be null)
     * @param minPrice Minimum price (can be null)
     * @param maxPrice Maximum price (can be null)
     * @param nameKeyword Name keyword to search for (can be null)
     * @return List of products matching all specified criteria
     */
    public List<Product> searchProducts(String category, BigDecimal minPrice, 
                                        BigDecimal maxPrice, String nameKeyword) {
        return products.stream()
            .filter(product -> category == null || product.getCategory().equalsIgnoreCase(category))
            .filter(product -> minPrice == null || product.getPrice().compareTo(minPrice) >= 0)
            .filter(product -> maxPrice == null || product.getPrice().compareTo(maxPrice) <= 0)
            .filter(product -> nameKeyword == null || product.getName().toLowerCase().contains(nameKeyword.toLowerCase()))
            .collect(Collectors.toList());
    }

    /**
     * Get total number of products
     * @return Count of products
     */
    public int getTotalProductCount() {
        return products.size();
    }

    /**
     * Check if a product exists by ID
     * @param id Product ID
     * @return true if product exists, false otherwise
     */
    public boolean productExists(Long id) {
        return products.stream().anyMatch(product -> product.getId().equals(id));
    }
}
