# Inventory Management System API

## Project Overview
A Spring Boot-based Inventory Management System API following a monolithic architecture.  
It provides endpoints for basic product CRUD operations, stock management, low stock alerts, and robust validation.

---

## Features
- Create, read, update, and delete products
- Increase or decrease product stock with validation
- List products below their low-stock threshold (bonus)
- Input validation and global exception handling for clean error messages

---

## Technologies Used
- Java 21  
- Spring Boot (Web, Data JPA, Validation)  
- H2 Database (in-memory)  
- JUnit 5, Mockito for unit & controller testing  
- Maven for build management

---

## Setup Instructions

1. **Clone the Repository:**
git clone [https://github.com/Utkarsh1508/InventoryManagementAPI](https://github.com/Utkarsh1508/InventoryManagementAPI)

cd inventory-management

3. **Build the Project:**
mvn clean install

4. **Run the Application:**
mvn spring-boot:run

The API will be available at `http://localhost:8080`.

4. **Access H2 Database Console (optional):**
- URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:inventorydb`
- Username: `user`
- Password: `password`

---

## API Endpoints

| Method | Endpoint                         | Description                      |
|--------|----------------------------------|----------------------------------|
| POST   | /api/products                    | Create a new product             |
| GET    | /api/products/all                | Get all products                 |
| GET    | /api/products/{id}               | Get product by ID                |
| PUT    | /api/products/{id}               | Update product                   |
| DELETE | /api/products/{id}               | Delete product                   |
| POST   | /api/products/{id}/increase-stock| Increase stock quantity          |
| POST   | /api/products/{id}/decrease-stock| Decrease stock quantity          |
| GET    | /api/products/low-stock          | List products low on stock       |

---

## Testing

- **Unit tests:**  
Cover service methods for stock addition/removal and edge cases.
- **Controller/integration tests:**  
Verify proper HTTP responses and exception handling.
- **To run tests:**
mvn test

---

## Notes

- The project uses validation annotations and a global exception handler for clean, consistent error messages.
- Detected line separator or Git configuration dialogs may appear on first commit; choose the recommended options.
- The application uses in-memory H2 by default, but can be switched to another database with simple configuration.

---
