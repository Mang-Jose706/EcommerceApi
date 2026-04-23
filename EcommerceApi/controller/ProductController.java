package com.ws101.Cardeno.Gabito.EcommerceApi.controller;

import com.ws101.Cardeno.Gabito.EcommerceApi.exception.InvalidProductDataException;
import com.ws101.Cardeno.Gabito.EcommerceApi.exception.ProductNotFoundException;
import com.ws101.Cardeno.Gabito.EcommerceApi.model.Product;
import com.ws101.Cardeno.Gabito.EcommerceApi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Product API endpoints
 * Base path: /api/v1/products
 */
@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * GET /api/v1/products - Retrieve all products
     * @return ResponseEntity with list of all products
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/v1/products/{id} - Retrieve a single product by ID
     * @param id Product ID
     * @return Product if found
     * @throws ProductNotFoundException if product not found (404)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    /**
     * GET /api/v1/products/filter?filterType=<type>&filterValue=<value>
     * Filter products by category, price range, name, or stock status
     * 
     * Query Parameters:
     * - filterType: "category", "name", "priceMin", "priceMax", "priceRange", "inStock"
     * - filterValue: The value to filter by (e.g., "Uniforms", "school", "100")
     * 
     * @param filterType Type of filter to apply
     * @param fList of filtered products
     * @throws InvalidProductDataException if invalid filter parameters
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam String filterType,
            @RequestParam(required = false) String filterValue) {
        
        List<Product> filteredProducts;

        switch (filterType.toLowerCase()) {
            case "category":
                if (filterValue == null || filterValue.isEmpty()) {
                    throw new InvalidProductDataException("Filter value cannot be empty for category filter");
                }
                filteredProducts = productService.filterByCategory(filterValue);
                break;

            case "name":
                if (filterValue == null || filterValue.isEmpty()) {
                    throw new InvalidProductDataException("Filter value cannot be empty for name filter");
                }
                filteredProducts = productService.filterByName(filterValue);
                break;

            case "pricerange":
            case "price":
                if (filterValue == null || filterValue.isEmpty()) {
                    throw new InvalidProductDataException("Filter value cannot be empty for price filter");
                }
                // Expected format: "min-max" e.g., "100-500"
                String[] prices = filterValue.split("-");
                if (prices.length != 2) {
                    throw new InvalidProductDataException("Price range must be in format 'min-max' (e.g., '100-500')");
                }
                try {
                    BigDecimal minPrice = new BigDecimal(prices[0].trim());
                    BigDecimal maxPrice = new BigDecimal(prices[1].trim());
                    filteredProducts = productService.filterByPriceRange(minPrice, maxPrice);
                } catch (NumberFormatException e) {
                    throw new InvalidProductDataException("Price values must be valid numbers", e);
                }
                break;

            case "instock":
            case "stock":
                filteredProducts = productService.getInStockProducts();
                break;

            default:
                throw new InvalidProductDataException("Unknown filter type: " + filterType + ". Valid types are: category, name, price, inStock"
                return ResponseEntity.badRequest().body(null);
        }

        return ResponseEntity.ok(filteredProducts);
    }

    /**
     * POST /api/v1/products - Create a new product
     * @param product Product object to create (without ID)
     * @throws InvalidProductDataException if required fields are missing (400)
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // Validate required fields
        if (product.getName() == null || product.getName().isEmpty()) {
            throw new InvalidProductDataException("Product name is required");
        }
        if (product.getPrice() == null) {
            throw new InvalidProductDataException("Product price is required");
        }
        if (product.getCategory() == null || product.getCategory().isEmpty()) {
            throw new InvalidProductDataException("Product category is required");
        }
        if (product.getStockQuantity() == null) {
            throw new InvalidProductDataException("Product stock quantity is required"
            return ResponseEntity.badRequest().build();
        }

        Product createdProduct = productService.cr
     * @throws ProductNotFoundException if product not found (404)
     * @throws InvalidProductDataException if required fields are missing (400)
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product productDetails) {
        
        // Validate required fields
        if (productDetails.getName() == null || productDetails.getName().isEmpty()) {
            throw new InvalidProductDataException("Product name is required");
        }
        if (productDetails.getPrice() == null) {
            throw new InvalidProductDataException("Product price is required");
        }
        if (productDetails.getCategory() == null || productDetails.getCategory().isEmpty()) {
            throw new InvalidProductDataException("Product category is required");
        }
        if (productDetails.getStockQuantity() == null) {
            throw new InvalidProductDataException("Product stock quantity is required");
        }

        Optional<Product> updatedProduct = productService.updateProduct(id, productDetails);
        return updatedProduct.map(ResponseEntity::
     * @throws ProductNotFoundException if product not found (404)
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Product> partialUpdateProduct(
            @PathVariable Long id,
            @RequestBody Product productDetails) {
        
        Optional<Product> existingProduct = productService.getProductById(id);
        
        if (existingProduct.isEmpty()) {
            throw new ProductNotFoundException(id

    /**
     * PATCH /api/v1/products/{id} - Partially update a product
     * Only updates provided fields, leaving others unchanged
     * @param id Product ID to update
     * @param productDetails Partial product information to update
     * @return ResponseEntity with updated product or 404 if not found
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Product> partialUpdateProduct(
            @PathVariable Long id,
            @RequestBody Product productDetails) {
        
        Optional<Product> existingProduct = productService.getProductById(id);
        
        if (existingProduct.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = existingProduct.get();

        // Update only provided fields
        if (productDetails.getName() != null && !productDetails.getName().isEmpty()) {
            product.setName(productDetails.getName());
        }
        if (productDetails.getDescription() != null && !productDetails.getDescription().isEmpty()) {
            product.setDescription(productDetails.getDescription());
        }
        if (productDetails.getPrice() != null) {
            product.setPrice(productDetails.getPrice());
        }
        if (productDetails.getCategory() != null && !productDetails.getCategory().isEmpty()) {
            product.setCategory(productDetails.getCategory());
        }
        if (productDetails.getStockQuantity() != null) {
            product.setStockQuantity(productDetails.getStockQuantity());
        }
        if (productDetails.getImageUrl() != null && !productDetails.getImageUrl().isEmpty()) {
            product.setImageUrl(productDetails.getImageUrl());
     * @throws ProductNotFoundException if product not found (404)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (!productService.deleteProduct(id)) {
            throw new ProductNotFoundException(id);
        }
        return ResponseEntity.noContent().build();LETE /api/v1/products/{id} - Delete a product
     * @param id Product ID to delete
     * @return ResponseEntity with 204 No Content if successful, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * GET /api/v1/products/count - Get total number of products
     * @return ResponseEntity with product count
     */
    @GetMapping("/count")
    public ResponseEntity<Integer> getProductCount() {
        int count = productService.getTotalProductCount();
        return ResponseEntity.ok(count);
    }

    /**
     * GET /api/v1/products/search - Advanced search with multiple filters
     * Query Parameters (all optional):
     * - category: Filter by category
     * - minPrice: Minimum price
     * - maxPrice: Maximum price
     * - name: Search by product name (substring match)
     * 
     * @param category Product category (optional)
     * @param minPrice Minimum price (optional)
     * @param maxPrice Maximum price (optional)
     * @param name Product name keyword (optional)
     * @return ResponseEntity with search results
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String name) {
        
        List<Product> results = productService.searchProducts(category, minPrice, maxPrice, name);
        return ResponseEntity.ok(results);
    }
}
