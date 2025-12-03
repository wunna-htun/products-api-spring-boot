

# Spring Boot Application – Complete Setup Guide

## ✅ Requirements Met

1. ✅ **Java Spring Boot Application** – Full REST API implemented
2. ✅ **Project Structure** – Proper MVC layering
3. ✅ **API Testing via Postman** – Full collection provided
4. ✅ **Request/Response Logging** – HTTP filter + log files
5. ✅ **MSSQL Database Connection** – Configured with `@Transactional`
6. ✅ **GET with Pagination** – 10 records per page
7. ✅ **Nested External API Calls** – JSONPlaceholder integration
8. ✅ **Product CRUD API** – Create / Update / Delete / Quantity update

---

## 📋 Prerequisites

* **Java 17 or higher**
* **Maven 3.6+**
* **Microsoft SQL Server**
* **Postman**
* **IDE** – IntelliJ IDEA / Eclipse / VS Code

---

## 🗄️ Database Setup

### Step 1: Install MSSQL

1. Download and install Microsoft SQL Server
2. Enable **Mixed Mode Authentication** (SQL + Windows Auth)
3. Install **SSMS** or **Azure Data Studio**

### Step 2: Create Database

```sql
CREATE DATABASE TESTDB;
GO
```

> No need to manually create tables — Spring Boot will auto-generate them on startup.

---

## 🛠 Configure `application.properties`

```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=TESTDB;encrypt=true;trustServerCertificate=true
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## 🚀 Project Setup & Run

```bash
cd demo
mvn clean install
mvn spring-boot:run
```

Or run the JAR:

```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Application runs on:

👉 [http://localhost:8080](http://localhost:8080)

---

## 🧪 Postman Setup


### 📥 Postman Instructions

1. Import the file **`Products Demo API.postman_collection.json`** into Postman.
2. Inside Postman, open the folder **“Bulk Insert Products”**.
3. Run the requests inside that folder to **automatically create sample products** in the database.

2. Test endpoints like:

   * Create Product
   * Update Product
   * Update Quantity
   * Paginated Listing
   * Delete Product
   

---

# 📦 Product API Endpoints (From `ProductController`)

---

## 📌 **Test Endpoints (Quick Summary Table)**

| Feature                           | Method     | Endpoint                                 | Description                        |
| --------------------------------- | ---------- | ---------------------------------------- | ---------------------------------- |
| Create Product                    | **POST**   | `/api/products`                          | Creates a new product              |
| Update Product                    | **PUT**    | `/api/products/{id}`                     | Updates product details            |
| Update Quantity                   | **PATCH**  | `/api/products/{id}/quantity`            | Increases or decreases quantity    |
| Paginated Listing                 | **GET**    | `/api/products/paginated?page=0&size=10` | Returns paginated product list     |
| Delete by ID                      | **DELETE** | `/api/products/{id}`                     | Deletes a product                  |

---


# 🌐 External API Integration

| Method | Endpoint                      | Description                |
| ------ | ----------------------------- | -------------------------- |
| GET    | `/api/external/user/{userId}` | Calls 3rd-party nested API |

---

# ✨ Key Features

* `@Transactional` used for product operations
* Paginated API using `Pageable`
* Request/Response logging → `logs/application.log`
* External API integration
* Custom exception handling

