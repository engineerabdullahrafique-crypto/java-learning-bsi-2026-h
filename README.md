# Shopping Cart Microservices

A two-microservice shopping cart system built with **Java 17**, **Spring Boot 3**, **Maven**, **MySQL**, and **REST**.

- **cart-service** (port 8080) – business logic, validation, cart calculations.
- **data-service** (port 8081) – pure data store, connects to MySQL, exposes REST API for CRUD.

---

## Architecture

[ Postman / Browser ]
|
cart-service (8080) data-service (8081)
| |
| RestTemplate / HTTP |
+-------------------------> | Spring Data JPA → MySQL
|

- `cart-service` never touches the database directly.
- `data-service` contains no business rules, only data access.
- Both services return a consistent `ApiResponseDto` wrapper.

---

## Prerequisites

| Software | Version |
|----------|---------|
| Java     | 17      |
| Maven    | 3.8+    |
| MySQL    | 8.0+    |

Make sure MySQL is running and you have a database named `cartdb` (or change settings in `application.properties`).

---

## Setup & Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/Backend-Test.git
cd Backend-Test

2. Configure the database

Open data-service/src/main/resources/application.properties and set your MySQL credentials:
properties

spring.datasource.url=jdbc:mysql://localhost:3306/cartdb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password

Same for cart-service if it needs a database?? (cart-service doesn't have a DB, but it has JPA deps from auto-config; you can ignore JPA in cart-service by excluding spring-boot-starter-data-jpa. If not, just keep that config blank.)
3. Start the data-service
bash

cd data-service
mvn spring-boot:run

Tables are created automatically (ddl-auto=create-drop) and seed data (data.sql) is loaded.
4. Start the cart-service
bash

cd ../cart-service
mvn spring-boot:run

Now both services are up.
API Documentation

All responses are wrapped in:
json

{
    "success": true/false,
    "message": "...",
    "data": {...}
}

Data Service (port 8081)
Items /api/data/items
Method	Endpoint	Description
GET	/	Get all items
GET	/{itemId}	Get item by ID (UUID)
GET	/upc/{upc}	Get item by UPC
Carts /api/data/carts
Method	Endpoint	Description
POST	/	Create a new cart
GET	/{cartId}	Get cart by ID (with items)
PUT	/{cartId}	Update cart totals
DELETE	/{cartId}	Delete cart and its items
DELETE	/{cartId}/items	Clear all items from cart
POST	/{cartId}/items	Add an item to the cart
PUT	/{cartId}/items/{itemId}	Update quantity of a cart item
DELETE	/{cartId}/items/{itemId}	Remove an item from cart
GET	/{cartId}/items	Get all items in a cart
Cart Service (port 8080) – Business Logic
Items /api/items
Method	Endpoint	Description
GET	/	Get all available items
GET	/{itemId}	Get one item by ID
Carts /api/carts
Method	Endpoint	Description
POST	/	Create a new cart (UUID generated)
GET	/{cartId}	Get cart with items and calculated totals
GET	/{cartId}/items	Get items of a cart
POST	/{cartId}/items	Add item (validates availability, duplicates)
PUT	/{cartId}/items/{itemId}	Update item quantity (recalculates totals)
DELETE	/{cartId}/items/{itemId}	Remove an item (recalculates)
DELETE	/{cartId}/items	Empty the cart (reset totals)
DELETE	/{cartId}	Delete the entire cart

Business rules summary:

    Item must exist in the database before adding to cart.

    Duplicate item addition returns 400 Bad Request.

    Totals (grandTotal, totalDiscount, itemCount) are recalculated after every modification.

    All validation errors return 400 with field-level details.

Testing

Each service has unit tests with >80% coverage (JUnit 5 + Mockito).
bash

# Run all tests for data-service
cd data-service
mvn clean test

# Run all tests for cart-service
cd ../cart-service
mvn clean test

No need for a running MySQL – the data-service tests mock all repositories. Cart-service tests mock the DataStoreClient.
Postman Collection

https://run.pstmn.io/button.svg
(You can create a collection manually using the endpoints above, or ask for a pre-built JSON file.)

To test manually:

    Start both services.

    Call GET http://localhost:8080/api/items to see the seed data.

    POST http://localhost:8080/api/carts to create a cart, copy the cartId.

    Use the returned UUID to test adding, updating, removing items.

Project Structure
text

Backend-Test/
├── cart-service/
│   ├── pom.xml
│   └── src/main/java/com/ab/cart_service/
│       ├── client/          (RestTemplate calls to data-service)
│       ├── config/
│       ├── controller/      (CartController, ItemController)
│       ├── dto/
│       ├── exception/
│       └── service/
├── data-service/
│   ├── pom.xml
│   └── src/main/java/com/ab/data_service/
│       ├── controller/      (CartDataController, ItemDataController)
│       ├── dto/
│       ├── entity/
│       ├── exception/
│       ├── mapper/          (MapStruct interfaces)
│       ├── repository/
│       └── service/

Common Issues
Problem	Solution
Port already in use	Kill existing process or change server.port
MySQL connection refused	Ensure MySQL is running, credentials correct
cartRepository.save(null) in tests	Missing toCartItemEntity mock; add stub in test
mvn command not found	Install Maven or use the Maven wrapper (./mvnw)
Development Notes

    No Lombok, no Spring Security – everything is beginner‑friendly.

    All ID fields are String (UUID).

    MapStruct is used only in data-service for entity ↔ DTO mapping.

    cart-service uses RestTemplate (blocking, simple).

    Every controller method returns ResponseEntity<ApiResponseDto>.

    Exception handling is centralised with @RestControllerAdvice.