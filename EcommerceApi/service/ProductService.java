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
     * Initialize the service with 10+ sample products
     */
    private void initializeSampleData() {
        products.add(new Product(nextId++, "Air Jordan 1 Retro High", 
            "Classic Air Jordan 1 Retro High shoe in black and white colorway", 
            new BigDecimal("150.00"), "Sneakers", 25, 
            "https://example.com/air-jordan-1.jpg"));
        
        products.add(new Product(nextId++, "Nike Air Force 1", 
            "The timeless Nike Air Force 1 in all white", 
            new BigDecimal("110.00"), "Sneakers", 40, 
            "https://example.com/air-force-1.jpg"));
        
        products.add(new Product(nextId++, "Adidas Ultraboost", 
            "Premium Adidas Ultraboost with boost cushioning technology", 
            new BigDecimal("180.00"), "Sneakers", 15, 
            "https://example.com/ultraboost.jpg"));
        
        products.add(new Product(nextId++, "Nike Running Shoe", 
            "Lightweight running shoe with responsive cushioning", 
            new BigDecimal("120.00"), "Running", 30, 
            "https://example.com/running-shoe.jpg"));
        
        products.add(new Product(nextId++, "Basketball Pro", 
            "Professional basketball shoe with ankle support", 
            new BigDecimal("200.00"), "Basketball", 18, 
            "https://example.com/basketball-pro.jpg"));
        
        products.add(new Product(nextId++, "IDLace Premium", 
            "Premium laced shoe with enhanced comfort and style", 
            new BigDecimal("95.00"), "Casual", 50, 
            "https://example.com/idlace-premium.jpg"));
        
        products.add(new Product(nextId++, "TypeA Classic", 
            "Classic design shoe with versatile styling options", 
            new BigDecimal("85.00"), "Casual", 60, 
            "https://example.com/type-a-classic.jpg"));
        
        products.add(new Product(nextId++, "TypeB Modern", 
            "Modern shoe design with cutting-edge technology", 
            new BigDecimal("175.00"), "Sneakers", 22, 
            "https://example.com/type-b-modern.jpg"));
        
        products.add(new Product(nextId++, "Casual Comfort", 
            "Everyday casual shoe with maximum comfort for all-day wear", 
            new BigDecimal("75.00"), "Casual", 35, 
            "https://example.com/casual-comfort.jpg"));
        
        products.add(new Product(nextId++, "Performance Elite", 
            "Elite performance shoe for athletes and fitness enthusiasts", 
            new BigDecimal("220.00"), "Athletic", 12, 
            "https://example.com/performance-elite.jpg"));
        
        products.add(new Product(nextId++, "Vintage Retro", 
            "Retro-inspired shoe with vintage aesthetic and modern comfort", 
            new BigDecimal("130.00"), "Casual", 28, 
            "https://example.com/vintage-retro.jpg"));
        
        products.add(new Product(nextId++, "Urban Street", 
            "Street-style shoe perfect for urban exploration", 
            new BigDecimal("105.00"), "Casual", 45, 
            "https://example.com/urban-street.jpg"));
        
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
