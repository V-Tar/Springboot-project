# Restaurant App

Restaurant ordering app using QR codes at each "table" to order food.

> **note:** This is a first sketch for a project and is not final

## Purpose
Lets people order food as soon as they sit down at the table and get ready to eat.
Staff have a dashboard to view the orders and manage the tables.

## Resources
| Resources       | Fields
| Order           | table, dishes, status (pending, served, canceled), time placed
| Dish            | name, price, category (starter, main, dessert)
| RestaurantTable | table number, token (UUID)

## use cases

1. Customers: picks table
2. Customers: view the menu
3. Customers: place order
4. staff: dashboard
5. staff: changing status
6. staff: resets table 

## Database

PostgreSQL because it will be a fixed structure database.

## Technologies
- Java 21
- Spring Boot 4.1.3
- Spring Web MVC
- Thymeleaf
- Maven

## how to run
1. Clone repo
2. Start the app with `mvn spring-boot:run` 
3. Open `http://localhost:8080/` in your browser

## planned features
1. QR code scanning
2. Payment before order 
