package com.ws101.Cardeno.Gabito.EcommerceApi.controller;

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
     * @return ResponseEntity with product if found, 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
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
     * @param filterValue Value to filter by
     * @return ResponseEntity with filtered products
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam String filterType,
            @RequestParam(required = false) String filterValue) {
        
        List<Product> filteredProducts;

        switch (filterType.toLowerCase()) {
            case "category":
                if (filterValue == null || filterValue.isEmpty()) {
                    return ResponseEntity.badRequest().build();
                }
                filteredProducts = productService.filterByCategory(filterValue);
                break;

            case "name":
                if (filterValue == null || filterValue.isEmpty()) {
                    return ResponseEntity.badRequest().build();
                }
                filteredProducts = productService.filterByName(filterValue);
                break;

            case "pricerange":
            case "price":
                if (filterValue == null || filterValue.isEmpty()) {
                    return ResponseEntity.badRequest().build();
                }
                // Expected format: "min-max" e.g., "100-500"
                String[] prices = filterValue.split("-");
                if (prices.length != 2) {
                    return ResponseEntity.badRequest().build();
                }
                try {
                    BigDecimal minPrice = new BigDecimal(prices[0].trim());
                    BigDecimal maxPrice = new BigDecimal(prices[1].trim());
                    filteredProducts = productService.filterByPriceRange(minPrice, maxPrice);
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest().build();
                }
                break;

            case "instock":
            case "stock":
                filteredProducts = productService.getInStockProducts();
                break;

            default:
                return ResponseEntity.badRequest().body(null);
        }

        return ResponseEntity.ok(filteredProducts);
    }

    /**
     * POST /api/v1/products - Create a new product
     * @param product Product object to create (without ID)
     * @return ResponseEntity with created product and 201 status
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // Validate required fields
        if (product.getName() == null || product.getName().isEmpty() ||
            product.getPrice() == null || product.getCategory() == null ||
            product.getStockQuantity() == null) {
            return ResponseEntity.badRequest().build();
        }

        Product createdProduct = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    /**
     * PUT /api/v1/products/{id} - Replace an entire product
     * @param id Product ID to update
     * @param productDetails Complete product information to replace
     * @return ResponseEntity with updated product or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product productDetails) {
        
        // Validate required fields
        if (productDetails.getName() == null || productDetails.getName().isEmpty() ||
            productDetails.getPrice() == null || productDetails.getCategory() == null ||
            productDetails.getStockQuantity() == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<Product> updatedProduct = productService.updateProduct(id, productDetails);
        return updatedProduct.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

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
        }

        product.setUpdatedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(product);
    }

    /**
     * DELETE /api/v1/products/{id} - Delete a product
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
