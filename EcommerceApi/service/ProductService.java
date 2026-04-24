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
 * 
 * <p>This service provides comprehensive CRUD operations and advanced filtering capabilities
 * for school uniforms and accessories e-commerce products. All data is stored in memory using
 * a {@code List<Product>} and is reset on application startup.</p>
 * 
 * <p><b>Features:</b></p>
 * <ul>
 *   <li>Complete CRUD operations (Create, Read, Update, Delete)</li>
 *   <li>Filtering by category, price range, name, and stock availability</li>
 *   <li>Advanced multi-criteria search functionality</li>
 *   <li>Automatic ID generation using counter-based strategy</li>
 *   <li>Timestamp tracking for audit trails (createdAt, updatedAt)</li>
 *   <li>In-memory storage with 11 pre-loaded sample products</li>
 * </ul>
 * 
 * <p><b>Usage Example:</b></p>
 * <pre>{@code
 * @Autowired
 * private ProductService productService;
 * 
 * // Get all products
 * List<Product> allProducts = productService.getAllProducts();
 * 
 * // Search with multiple criteria
 * List<Product> filtered = productService.searchProducts(
 *     "Uniforms",                          // category
 *     new BigDecimal("500.00"),            // minPrice
 *     new BigDecimal("1100.00"),           // maxPrice
 *     "Type-A"                             // nameKeyword
 * );
 * }</pre>
 * 
 * <p><b>Limitations:</b></p>
 * <ul>
 *   <li>Data is lost on application restart (no persistence layer)</li>
 *   <li>Not suitable for concurrent write operations (no transaction support)</li>
 *   <li>No pagination support (all results returned at once)</li>
 * </ul>
 * 
 * @author Jose Manuel Cardeño
 * @version 1.0
 * @since April 2026
 * @see Product
 * @see org.springframework.stereotype.Service
 */
@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private long nextId = 1;

    /**
     * Constructs a new ProductService and initializes sample product data.
     * 
     * <p>The constructor automatically calls {@link #initializeSampleData()} to populate
     * the service with 11 pre-configured sample products aligned with the frontend interface.
     * This ensures the service always has data available on startup.</p>
     */
    public ProductService() {
        initializeSampleData();
    }

    /**
     * Initializes the service with 11 sample products for e-commerce testing and demonstration.
     * 
     * <p>This method is called during service construction to populate the in-memory product list.
     * Sample products include:</p>
     * <ul>
     *   <li>5 Uniform products (Type-A, Type-B, Polo Shirt, Type-A Navy, Polo Shirt White)</li>
     *   <li>2 PE Uniform products (Type-A and Type-B)</li>
     *   <li>4 Accessory products (ID Laces in variants, School Tie)</li>
     * </ul>
     * 
     * <p>Each product is automatically assigned:</p>
     * <ul>
     *   <li>Unique ID from counter-based generation</li>
     *   <li>Current timestamp for createdAt and updatedAt fields</li>
     * </ul>
     * 
     * @see #ProductService()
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
     * Retrieves all products from the in-memory storage.
     * 
     * <p>This method returns a defensive copy of the internal product list to prevent
     * external modification of the stored data. If no products exist, an empty list is returned.</p>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(n) for the new ArrayList copy</p>
     * 
     * @return a {@code List<Product>} containing all products in the system, or an empty list
     *         if no products are available. Never returns null.
     * 
     * @see #getProductById(Long)
     * @see #filterByCategory(String)
     * @see #getTotalProductCount()
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    /**
     * Retrieves a single product by its unique ID.
     * 
     * <p>Searches the product list for a product with the specified ID and returns it wrapped
     * in an {@code Optional}. If no product with the given ID exists, an empty Optional is returned.
     * This method performs a linear search through the product list.</p>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(1) constant space</p>
     * 
     * @param id the unique product identifier to search for. Must not be null.
     * @return an {@code Optional<Product>} containing the product if found, or an empty Optional
     *         if no product with the specified ID exists
     * 
     * @throws NullPointerException if id parameter is null
     * 
     * @see #getAllProducts()
     * @see Product#getId()
     */
    public Optional<Product> getProductById(Long id) {
        return products.stream()
            .filter(product -> product.getId().equals(id))
            .findFirst();
    }

    /**
     * Creates and persists a new product with automatically assigned ID and timestamps.
     * 
     * <p>This method adds a new product to the in-memory storage. The product's ID is automatically
     * generated using an incrementing counter strategy, and both creation and update timestamps
     * are set to the current time. The product object is modified in-place and then added to storage.</p>
     * 
     * <p><b>Behavior:</b></p>
     * <ul>
     *   <li>Auto-generates unique ID (nextId++)</li>
     *   <li>Sets createdAt to current system time</li>
     *   <li>Sets updatedAt to current system time</li>
     *   <li>Adds product to internal list</li>
     *   <li>Returns the modified product</li>
     * </ul>
     * 
     * <p><b>Time Complexity:</b> O(1) amortized<br>
     * <b>Space Complexity:</b> O(1) for storage</p>
     * 
     * @param product the product to create. The ID field of this product will be overwritten
     *                with an auto-generated value. Must not be null.
     * @return the created product with assigned ID and timestamps set
     * 
     * @throws NullPointerException if product parameter is null
     * 
     * @see #updateProduct(Long, Product)
     * @see #deleteProduct(Long)
     * @see Product#setId(Long)
     * @see Product#setCreatedAt(LocalDateTime)
     */
    public Product createProduct(Product product) {
        product.setId(nextId++);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        products.add(product);
        return product;
    }

    /**
     * Updates an existing product with new details and current timestamp.
     * 
     * <p>This method retrieves the product with the specified ID and updates its mutable fields
     * (name, description, price, category, stockQuantity, imageUrl) with values from the provided
     * product details object. The product ID and createdAt timestamp are never modified. The updatedAt
     * timestamp is automatically set to the current time.</p>
     * 
     * <p><b>Behavior:</b></p>
     * <ul>
     *   <li>Searches for product by ID</li>
     *   <li>If found, updates all mutable fields</li>
     *   <li>Sets updatedAt to current system time</li>
     *   <li>Returns Optional with updated product</li>
     *   <li>If not found, returns empty Optional</li>
     * </ul>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(1) constant space</p>
     * 
     * @param id the ID of the product to update. Must not be null.
     * @param productDetails object containing the updated product information. The ID and createdAt
     *                       fields from this object are ignored. Must not be null.
     * @return an {@code Optional<Product>} containing the updated product if found, or an empty
     *         Optional if no product with the specified ID exists
     * 
     * @throws NullPointerException if id or productDetails is null
     * 
     * @see #getProductById(Long)
     * @see #createProduct(Product)
     * @see Product#setUpdatedAt(LocalDateTime)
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
     * Deletes a product from storage by its unique ID.
     * 
     * <p>This method searches for and removes the product with the specified ID from the in-memory
     * storage. If a matching product is found, it is removed and the method returns true. If no
     * product with the specified ID exists, the list remains unchanged and the method returns false.</p>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(1) constant space</p>
     * 
     * @param id the ID of the product to delete. Must not be null.
     * @return {@code true} if a product with the specified ID was found and deleted;
     *         {@code false} if no product with the specified ID exists
     * 
     * @throws NullPointerException if id parameter is null
     * 
     * @see #createProduct(Product)
     * @see #updateProduct(Long, Product)
     * @see #productExists(Long)
     */
    public boolean deleteProduct(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }

    /**
     * Filters products by category name using case-insensitive matching.
     * 
     * <p>This method returns all products whose category matches the specified category string.
     * The comparison is case-insensitive (e.g., "uniforms" matches "Uniforms"). The original
     * product list is not modified; a new filtered list is returned.</p>
     * 
     * <p><b>Example:</b></p>
     * <pre>{@code
     * List<Product> uniforms = productService.filterByCategory("Uniforms");
     * List<Product> accessories = productService.filterByCategory("Accessories");
     * }</pre>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(m) where m is the number of products in the result</p>
     * 
     * @param category the category name to filter by. Case-insensitive matching is used.
     *                Must not be null.
     * @return a {@code List<Product>} containing all products in the specified category, or an empty
     *         list if no products match the category
     * 
     * @throws NullPointerException if category parameter is null
     * 
     * @see #filterByPriceRange(BigDecimal, BigDecimal)
     * @see #filterByName(String)
     * @see #searchProducts(String, BigDecimal, BigDecimal, String)
     */
    public List<Product> filterByCategory(String category) {
        return products.stream()
            .filter(product -> product.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    /**
     * Filters products by price range (inclusive bounds).
     * 
     * <p>This method returns all products whose price falls within the specified range, including
     * the boundary values. For example, filtering from 500 to 1000 will include products priced
     * at exactly 500 and exactly 1000.</p>
     * 
     * <p><b>Example:</b></p>
     * <pre>{@code
     * BigDecimal min = new BigDecimal("500.00");
     * BigDecimal max = new BigDecimal("1000.00");
     * List<Product> filtered = productService.filterByPriceRange(min, max);
     * }</pre>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(m) where m is the number of products in the result</p>
     * 
     * @param minPrice the minimum price boundary (inclusive). Must not be null and must be non-negative.
     * @param maxPrice the maximum price boundary (inclusive). Must not be null and must be >= minPrice.
     * @return a {@code List<Product>} containing all products with price between minPrice and maxPrice
     *         (inclusive), or an empty list if no products fall within the range
     * 
     * @throws NullPointerException if minPrice or maxPrice is null
     * 
     * @see #filterByCategory(String)
     * @see #filterByName(String)
     * @see #searchProducts(String, BigDecimal, BigDecimal, String)
     */
    public List<Product> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return products.stream()
            .filter(product -> product.getPrice().compareTo(minPrice) >= 0 
                && product.getPrice().compareTo(maxPrice) <= 0)
            .collect(Collectors.toList());
    }

    /**
     * Filters products by product name using case-insensitive substring matching.
     * 
     * <p>This method returns all products whose name contains the specified search string (case-insensitive).
     * For example, searching for "uniform" will match "Type-A Uniform", "Type-B Uniform", etc.</p>
     * 
     * <p><b>Example:</b></p>
     * <pre>{@code
     * List<Product> uniforms = productService.filterByName("Uniform");
     * List<Product> laces = productService.filterByName("Lace");
     * }</pre>
     * 
     * <p><b>Time Complexity:</b> O(n*m) where n is products and m is average name length<br>
     * <b>Space Complexity:</b> O(k) where k is the number of matching products</p>
     * 
     * @param name the search string to match against product names. Case-insensitive substring
     *             matching is used. Must not be null.
     * @return a {@code List<Product>} containing all products whose name contains the search string,
     *         or an empty list if no products match
     * 
     * @throws NullPointerException if name parameter is null
     * 
     * @see #filterByCategory(String)
     * @see #filterByPriceRange(BigDecimal, BigDecimal)
     * @see #searchProducts(String, BigDecimal, BigDecimal, String)
     */
    public List<Product> filterByName(String name) {
        return products.stream()
            .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());
    }

    /**
     * Retrieves all products currently in stock.
     * 
     * <p>This method returns all products with a stock quantity greater than zero (0).
     * Products with zero or negative stock are excluded from the results.</p>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(m) where m is the number of in-stock products</p>
     * 
     * @return a {@code List<Product>} containing all products that are currently in stock,
     *         or an empty list if no products are in stock
     * 
     * @see #filterByCategory(String)
     * @see #filterByPriceRange(BigDecimal, BigDecimal)
     * @see #searchProducts(String, BigDecimal, BigDecimal, String)
     */
    public List<Product> getInStockProducts() {
        return products.stream()
            .filter(product -> product.getStockQuantity() > 0)
            .collect(Collectors.toList());
    }

    /**
     * Searches products using multiple filter criteria with optional parameters.
     * 
     * <p>This method performs advanced filtering on the product inventory using any combination
     * of category, price range, and name keyword filters. All specified criteria are combined
     * with AND logic (a product must match all non-null criteria). Optional parameters (those
     * set to null) are ignored in the filter.</p>
     * 
     * <p><b>Filtering Logic:</b></p>
     * <ul>
     *   <li>If category is null, category filter is skipped</li>
     *   <li>If minPrice is null, minimum price filter is skipped</li>
     *   <li>If maxPrice is null, maximum price filter is skipped</li>
     *   <li>If nameKeyword is null, name filter is skipped</li>
     * </ul>
     * 
     * <p><b>Example:</b></p>
     * <pre>{@code
     * // Find all uniforms under 1100
     * List<Product> results = productService.searchProducts(
     *     "Uniforms",                          // category
     *     new BigDecimal("500.00"),            // minPrice
     *     new BigDecimal("1100.00"),           // maxPrice
     *     null                                 // no name filter
     * );
     * 
     * // Find PE uniforms with "Type-A"
     * List<Product> peUniforms = productService.searchProducts(
     *     "PE Uniforms",                       // category
     *     null,                                // any price
     *     null,                                // any price
     *     "Type-A"                             // name contains "Type-A"
     * );
     * }</pre>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(m) where m is the number of matching products</p>
     * 
     * @param category the category filter (case-insensitive), or null to skip category filter
     * @param minPrice the minimum price boundary (inclusive), or null to skip minimum price filter
     * @param maxPrice the maximum price boundary (inclusive), or null to skip maximum price filter
     * @param nameKeyword the product name keyword to match (case-insensitive substring), or null
     *                    to skip name filter
     * @return a {@code List<Product>} containing all products matching all specified non-null criteria,
     *         or an empty list if no products match the combined filters
     * 
     * @see #filterByCategory(String)
     * @see #filterByPriceRange(BigDecimal, BigDecimal)
     * @see #filterByName(String)
     * @see #getInStockProducts()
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
     * Retrieves the total number of products currently stored.
     * 
     * <p>This method returns the count of all products in the in-memory storage, regardless of
     * category, price, or stock status.</p>
     * 
     * <p><b>Time Complexity:</b> O(1) constant time<br>
     * <b>Space Complexity:</b> O(1) constant space</p>
     * 
     * @return the number of products currently in storage (0 if empty)
     * 
     * @see #getAllProducts()
     * @see #getTotalProductCount()
     */
    public int getTotalProductCount() {
        return products.size();
    }

    /**
     * Checks whether a product with the specified ID exists in storage.
     * 
     * <p>This is a convenience method useful for validation before attempting to update or delete
     * a product. It performs a simple existence check without retrieving the product object itself.</p>
     * 
     * <p><b>Time Complexity:</b> O(n) where n is the number of products<br>
     * <b>Space Complexity:</b> O(1) constant space</p>
     * 
     * @param id the ID to check for existence. Must not be null.
     * @return {@code true} if a product with the specified ID exists; {@code false} otherwise
     * 
     * @throws NullPointerException if id parameter is null
     * 
     * @see #getProductById(Long)
     * @see #deleteProduct(Long)
     * @see #updateProduct(Long, Product)
     */
    public boolean productExists(Long id) {
        return products.stream().anyMatch(product -> product.getId().equals(id));
    }
}
