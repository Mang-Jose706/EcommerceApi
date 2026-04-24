# E-Commerce API - School Uniforms & Accessories

A RESTful API for managing school uniforms and accessories inventory. Built with Spring Boot 4.0.5 and Java 26, this API provides comprehensive product management capabilities with in-memory data storage.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [API Endpoints](#api-endpoints)
- [Request Examples](#request-examples)
- [Response Examples](#response-examples)
- [Error Handling](#error-handling)
- [Sample Products](#sample-products)
- [Known Limitations](#known-limitations)
- [Troubleshooting](#troubleshooting)
- [Future Enhancements](#future-enhancements)

## ✨ Features

- **Complete CRUD Operations**: Create, read, update, and delete products
- **Advanced Filtering**: Filter by category, price range, name, and stock availability
- **Multi-Criteria Search**: Search products using multiple filters simultaneously
- **Automatic Inventory Management**: Set and track stock quantities
- **Timestamp Tracking**: Automatic creation and update timestamps for audit trails
- **Error Handling**: Comprehensive error responses with meaningful messages
- **In-Memory Storage**: Fast, no-database-required data storage
- **RESTful API Design**: Follows REST principles and HTTP conventions

## 🛠 Technology Stack

- **Language**: Java 26
- **Framework**: Spring Boot 4.0.5
- **Build Tool**: Gradle 8.0+
- **ORM**: JPA/Hibernate (Entity mapping)
- **Dependency Injection**: Spring IoC Container
- **Code Generation**: Lombok
- **API Protocol**: RESTful HTTP/JSON

## 📦 Prerequisites

Before running the application, ensure you have:

- **Java Development Kit (JDK)**: Version 26 or higher
  - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
  - Verify installation: `java -version`

- **Gradle**: Version 8.0 or higher (included via Gradle wrapper)
  - Verify installation: `gradle -v`

- **Git**: For version control (optional but recommended)

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/Mang-Jose706/EcommerceApi.git
cd EcommerceApi
```

### Step 2: Build the Project

Using Gradle wrapper (recommended):

```bash
# On Windows
gradlew.bat build

# On macOS/Linux
./gradlew build
```

Or if Gradle is globally installed:

```bash
gradle build
```

### Step 3: Run the Application

Using Spring Boot:

```bash
gradle bootRun
```

Or build and run the JAR:

```bash
gradle build
java -jar build/libs/EcommerceApi-0.0.1-SNAPSHOT.jar
```

### Step 4: Verify the Application

The API will be available at: `http://localhost:8080`

Test with:

```bash
curl http://localhost:8080/api/v1/products
```

Expected response: JSON array of products

## 📡 API Endpoints

All endpoints are prefixed with `/api/v1/products`

### GET Endpoints

#### 1. Get All Products

```http
GET /api/v1/products
```

**Parameters**: None

**Response**: 
- Status: `200 OK`
- Body: Array of all products

**Example**:
```bash
curl -X GET http://localhost:8080/api/v1/products
```

#### 2. Get Product by ID

```http
GET /api/v1/products/{id}
```

**Parameters**:
- `id` (path): Product ID (Long)

**Response**:
- Status: `200 OK` (if found)
- Status: `404 Not Found` (if not found)

**Example**:
```bash
curl -X GET http://localhost:8080/api/v1/products/1
```

#### 3. Filter by Category

```http
GET /api/v1/products/filter/category
```

**Parameters**:
- `category` (query): Category name (String)

**Response**: Array of products in the category

**Example**:
```bash
curl -X GET "http://localhost:8080/api/v1/products/filter/category?category=Uniforms"
```

#### 4. Filter by Price Range

```http
GET /api/v1/products/filter/price
```

**Parameters**:
- `minPrice` (query): Minimum price (BigDecimal)
- `maxPrice` (query): Maximum price (BigDecimal)

**Response**: Array of products within price range

**Example**:
```bash
curl -X GET "http://localhost:8080/api/v1/products/filter/price?minPrice=500&maxPrice=1000"
```

#### 5. Filter by Name

```http
GET /api/v1/products/filter/name
```

**Parameters**:
- `name` (query): Product name or partial name (String)

**Response**: Array of products matching the name

**Example**:
```bash
curl -X GET "http://localhost:8080/api/v1/products/filter/name?name=Uniform"
```

#### 6. Get In-Stock Products

```http
GET /api/v1/products/filter/in-stock
```

**Parameters**: None

**Response**: Array of products with stock > 0

**Example**:
```bash
curl -X GET http://localhost:8080/api/v1/products/filter/in-stock
```

#### 7. Advanced Search

```http
GET /api/v1/products/search
```

**Parameters**:
- `category` (query, optional): Category filter
- `minPrice` (query, optional): Minimum price
- `maxPrice` (query, optional): Maximum price
- `keyword` (query, optional): Name keyword

**Response**: Array of products matching all criteria

**Example**:
```bash
curl -X GET "http://localhost:8080/api/v1/products/search?category=Uniforms&minPrice=500&maxPrice=1000"
```

### POST Endpoints

#### 8. Create Product

```http
POST /api/v1/products
Content-Type: application/json

{
  "name": "Product Name",
  "description": "Product Description",
  "price": 1000.00,
  "category": "Category Name",
  "stockQuantity": 50,
  "imageUrl": ""
}
```

**Parameters**: None; JSON body contains product data

**Response**:
- Status: `201 Created`
- Body: Created product with auto-generated ID

**Example**:
```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "New Uniform",
    "description": "High quality uniform",
    "price": 950.00,
    "category": "Uniforms",
    "stockQuantity": 30,
    "imageUrl": ""
  }'
```

### PUT Endpoints

#### 9. Update Product

```http
PUT /api/v1/products/{id}
Content-Type: application/json

{
  "name": "Updated Name",
  "description": "Updated Description",
  "price": 1200.00,
  "category": "Updated Category",
  "stockQuantity": 45,
  "imageUrl": "url"
}
```

**Parameters**:
- `id` (path): Product ID to update

**Response**:
- Status: `200 OK` (if updated)
- Status: `404 Not Found` (if product not found)

**Example**:
```bash
curl -X PUT http://localhost:8080/api/v1/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Uniform",
    "description": "Premium quality uniform",
    "price": 1100.00,
    "category": "Uniforms",
    "stockQuantity": 40,
    "imageUrl": ""
  }'
```

### DELETE Endpoints

#### 10. Delete Product

```http
DELETE /api/v1/products/{id}
```

**Parameters**:
- `id` (path): Product ID to delete

**Response**:
- Status: `204 No Content` (if deleted)
- Status: `404 Not Found` (if product not found)

**Example**:
```bash
curl -X DELETE http://localhost:8080/api/v1/products/1
```

## 📝 Request Examples

### Create a New Product

```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "PE Uniform - Winter",
    "description": "Comfortable winter PE uniform with thermal lining",
    "price": 900.00,
    "category": "PE Uniforms",
    "stockQuantity": 55,
    "imageUrl": "https://example.com/pe-uniform-winter.jpg"
  }'
```

### Update Product Stock

```bash
curl -X PUT http://localhost:8080/api/v1/products/3 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Polo Shirt",
    "description": "Professional polo shirt suitable for formal events and casual gatherings",
    "price": 650.00,
    "category": "Uniforms",
    "stockQuantity": 50,
    "imageUrl": ""
  }'
```

### Filter Multiple Criteria

```bash
curl -X GET "http://localhost:8080/api/v1/products/search?category=Uniforms&minPrice=500&maxPrice=1100"
```

## 📤 Response Examples

### Successful Product Retrieval (200 OK)

```json
{
  "id": 1,
  "name": "Type-A Uniform",
  "description": "Standard school Type-A uniform with premium fabric and comfortable fit",
  "price": 1050.00,
  "category": "Uniforms",
  "stockQuantity": 45,
  "imageUrl": "",
  "createdAt": "2026-04-24T10:30:00",
  "updatedAt": "2026-04-24T10:30:00"
}
```

### Product Not Found (404 Not Found)

```json
{
  "status": 404,
  "message": "Product Not Found",
  "details": "Product with ID 999 not found",
  "timestamp": "2026-04-24T10:35:22"
}
```

### Invalid Request Data (400 Bad Request)

```json
{
  "status": 400,
  "message": "Invalid Product Data",
  "details": "Price cannot be negative",
  "timestamp": "2026-04-24T10:40:15"
}
```

### List All Products (200 OK)

```json
[
  {
    "id": 1,
    "name": "Type-A Uniform",
    "description": "Standard school Type-A uniform",
    "price": 1050.00,
    "category": "Uniforms",
    "stockQuantity": 45,
    "imageUrl": "",
    "createdAt": "2026-04-24T10:30:00",
    "updatedAt": "2026-04-24T10:30:00"
  },
  {
    "id": 2,
    "name": "Type-B Uniform",
    "description": "Alternative school Type-B uniform",
    "price": 550.00,
    "category": "Uniforms",
    "stockQuantity": 52,
    "imageUrl": "",
    "createdAt": "2026-04-24T10:30:00",
    "updatedAt": "2026-04-24T10:30:00"
  }
]
```

## ❌ Error Handling

The API returns standardized error responses with the following status codes:

### HTTP Status Codes

| Status Code | Meaning | Scenario |
|---|---|---|
| 200 | OK | Successful GET/PUT request |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Invalid product data or parameters |
| 404 | Not Found | Product ID doesn't exist |
| 500 | Internal Server Error | Unexpected server error |

### Error Response Format

```json
{
  "status": 400,
  "message": "Error Category",
  "details": "Specific error description",
  "timestamp": "2026-04-24T10:45:30"
}
```

## 📦 Sample Products

The API comes pre-loaded with 11 sample products:

### Uniforms Category
- Type-A Uniform ($1,050.00, stock: 45)
- Type-B Uniform ($550.00, stock: 52)
- Polo Shirt ($650.00, stock: 38)
- Type-A Uniform - Navy ($1,080.00, stock: 35)
- Polo Shirt - White ($675.00, stock: 40)

### PE Uniforms Category
- Type-A PE Uniform ($850.00, stock: 60)
- Type-B PE Uniform ($450.00, stock: 72)

### Accessories Category
- ID Lace ($100.00, stock: 150)
- ID Lace - White ($120.00, stock: 130)
- ID Lace - Black ($110.00, stock: 120)
- School Tie ($250.00, stock: 80)

All sample products have automatic timestamps set on application startup.

## ⚠️ Known Limitations

1. **In-Memory Storage Only**: Data is stored in application memory and is lost on restart
   - No database persistence
   - Suitable for development and testing only
   - Production deployment requires database integration

2. **No Pagination**: All endpoints return full result sets
   - Large product lists may have performance implications
   - Future version will implement pagination

3. **No Authentication/Authorization**: All endpoints are publicly accessible
   - No user authentication required
   - No role-based access control
   - Production deployment should add security

4. **No Rate Limiting**: No request throttling or rate limiting
   - Potential for brute force or DoS attacks
   - Should be added for production use

5. **No Caching**: Each request queries the full product list
   - Repeated requests process from scratch
   - Could benefit from caching layer

6. **Single Instance Only**: API designed for single-server deployment
   - No distributed caching or session management
   - Not suitable for horizontal scaling without modifications

## 🔧 Troubleshooting

### Issue: Port 8080 Already in Use

**Solution**: Change the port in `application.properties`:

```properties
server.port=8081
```

Then restart the application.

### Issue: Gradle Build Fails

**Solution**: Clear the cache and rebuild:

```bash
gradle clean build
```

### Issue: API Returns 404 for All Endpoints

**Solution**: Ensure the application is running and check:

```bash
# Verify application is running
curl -X GET http://localhost:8080/api/v1/products

# Check logs for errors
# Application output should show: "Started EcommerceApiApplication in X.XXX seconds"
```

### Issue: Products Always Empty After Restart

**Expected Behavior**: This is by design. Sample data is reloaded on each application startup from the `initializeSampleData()` method.

### Issue: Request Returns 400 Bad Request

**Solution**: Verify request JSON format:

- Ensure all required fields are present
- Check field data types (price should be numeric, quantity should be integer)
- Validate JSON syntax (use JSON validator if unsure)

### Issue: ClassNotFoundException or Import Errors

**Solution**: Ensure all dependencies are downloaded:

```bash
gradle clean
gradle dependencies
gradle build
```

## 🚀 Future Enhancements

Planned features for future releases:

- **Database Integration**: Replace in-memory storage with persistent database (PostgreSQL/MySQL)
- **Authentication & Authorization**: Add JWT-based authentication and role-based access
- **Pagination & Sorting**: Implement page-based result sets and multiple sort options
- **Caching Layer**: Add Redis or Memcached for improved performance
- **Request Validation**: Enhanced JSR-303 validation with custom validators
- **API Versioning**: Support multiple API versions for backwards compatibility
- **Logging & Monitoring**: Comprehensive logging and application monitoring
- **Docker Support**: Containerization for easier deployment
- **Unit & Integration Tests**: Complete test coverage with JUnit 5 and Mockito
- **Swagger/OpenAPI**: Auto-generated API documentation and interactive UI
- **Rate Limiting**: Implement request throttling and quota management
- **WebSocket Support**: Real-time inventory updates
- **Batch Operations**: Bulk create/update/delete operations
- **Image Upload**: File upload support for product images

## 📄 License

This project is provided as-is for educational and commercial use.

## 👤 Author

**Jose Manuel Cardeño**
- GitHub: [@Mang-Jose706](https://github.com/Mang-Jose706)

## 📞 Support

For issues, questions, or contributions:

1. Check the [Troubleshooting](#troubleshooting) section
2. Review existing issues on GitHub
3. Create a new issue with detailed description
4. Submit pull requests with improvements

---

**Last Updated**: April 24, 2026  
**API Version**: 1.0  
**Spring Boot Version**: 4.0.5  
**Java Version**: 26
