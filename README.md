# Product Inventory REST API

A backend Product Inventory Management System developed using Spring Boot, Spring Data JPA, and MySQL.

This project provides complete CRUD operations to manage products with proper HTTP status codes using REST APIs.

---

## 🚀 Project Overview

This application is designed to manage product inventory in a business.

You can:

- Add new products
- View all products
- View product by ID
- Update product details
- Delete products
- Manage stock quantity

This project follows layered architecture used in real-world backend development.

---

## ✨ Features

✅ Create product records  
✅ Get all products  
✅ Get product by ID  
✅ Update product details  
✅ Delete product records  
✅ Proper HTTP Status Codes  
✅ RESTful API Design  
✅ MySQL Database Integration  
✅ Layered Architecture (Controller, Service, Repository)

---

## 🛠️ Technologies Used

| Technology       | Purpose |
|------------------|---------|
| Java 21          | Programming Language |
| Spring Boot      | Backend Framework |
| Spring Web       | REST API Development |
| Spring Data JPA  | Database Operations |
| Hibernate        | ORM Framework |
| MySQL            | Relational Database |
| Maven            | Build Tool |
| Lombok           | Boilerplate Code Reduction |

---

## 📂 Project Structure

```text
product-inventory-rest-api
│── src/main/java/com/code/Product_Inventory_Management
│   ├── controller
│   │   └── ProductController.java
│   ├── entitie
│   │   └── Product.java
│   ├── repository
│   │   └── ProductRepository.java
│   ├── services
│   │   ├── ProductService.java
│   │   └── ProductServiceImpl.java
│   └── ProductInventoryManagementApplication.java
│
│── src/main/resources
│   └── application.properties
│
│── pom.xml

🔌 API Endpoints with HTTP Status Codes
| Method | Endpoint       | Description        | Success Status |
| ------ | -------------- | ------------------ | -------------- |
| POST   | /products      | Create new product | 201 CREATED    |
| GET    | /products      | Get all products   | 200 OK         |
| GET    | /products/{id} | Get product by ID  | 200 OK         |
| PUT    | /products/{id} | Update product     | 200 OK         |
| DELETE | /products/{id} | Delete product     | 200 OK         |

