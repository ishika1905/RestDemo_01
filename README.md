# Product Management API

This project is a Spring Boot application for managing products. It provides RESTful APIs to interact with the product data.

## Technologies Used
- Java
- Spring Boot
- Maven

---

## REST Endpoints

### Product Controller

#### 1. Get All Products
- **Endpoint**: `/product`
- **Method**: `GET`
- **Description**: Retrieves a list of all products.
- **Response**:
  ```json
  [
    {
      "id": 1,
      "name": "Product Name",
      "price": 100.0
    }
  ]
