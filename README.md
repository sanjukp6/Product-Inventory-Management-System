# Product Inventory Management API
![banner](./assets/banner.jpg)

## Introduction
A professional, production-grade REST API built with **Spring Boot** for managing product inventory. This project demonstrates clean architecture, best coding practices, and modern API standards required for enterprise-level applications.

### Key Features
- **Full CRUD Operations**: Manage products with fields like SKU, Category, and Stock levels.
- **Pagination & Sorting**: Efficiently retrieve large datasets using Spring Data JPA pagination.
- **API Documentation**: Integrated **Swagger / OpenAPI 3.0** for interactive API testing.
- **Global Exception Handling**: Centralized error management for consistent API responses.
- **JPA Auditing**: Automatically tracks `createdAt` and `updatedAt` timestamps for every record.
- **Bean Validation**: Robust input validation using Hibernate Validator.

## Project Structure
The project follows the **Standard Layered Architecture (MVC)** to ensure separation of concerns and maintainability:

- `com.inventory.api.controller`: REST API endpoints and Swagger documentation.
- `com.inventory.api.service`: Business logic layer.
- `com.inventory.api.repository`: Data access layer using Spring Data JPA.
- `com.inventory.api.model.domain`: JPA Entities representing database tables.
- `com.inventory.api.model.dto`: Data Transfer Objects for decoupled API communication.
- `com.inventory.api.exception`: Global exception handlers and custom error models.
- `com.inventory.api.config`: Centralized configuration for ModelMapper and Auditing.

## Technology Stack
- **Java 11**
- **Spring Boot 2.5.3**
- **Spring Data JPA** (Hibernate)
- **H2 Database** (In-memory for development)
- **Lombok** (Boilerplate reduction)
- **ModelMapper** (Object mapping)
- **JUnit 5 & Mockito** (Testing)
- **SpringDoc OpenAPI** (Swagger UI)

## Getting Started

### Prerequisites
- Maven 3.6+
- JDK 11+

### Running the Application
1. Clone the repository.
2. Navigate to the project root.
3. Run using Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Access the API at `http://localhost:8080/api/v1/products`.
5. **Interactive Documentation**: Access Swagger UI at `http://localhost:8080/swagger-ui.html`.

## API Documentation (v1)

### 1. Create Product
- **URL**: `/api/v1/products`
- **Method**: `POST`
- **Body**:
  ```json
  {
    "name": "Mechanical Keyboard",
    "sku": "KB-001",
    "description": "RGB Gaming Keyboard",
    "category": "Electronics",
    "price": 89.99,
    "quantityInStock": 50,
    "supplier": "TechGear"
  }
  ```

### 2. Get All Products (Paginated)
- **URL**: `/api/v1/products?page=0&size=10&sort=name,asc`
- **Method**: `GET`

### 3. Update Stock
- **URL**: `/api/v1/products/{id}/stock?quantity=45`
- **Method**: `PATCH`

## Testing
To execute the unit and integration tests, run:
```bash
mvn test
```

---
*This project was developed as a demonstration of Spring Boot expertise for portfolio purposes.*