# Stock Management API

A RESTful API for managing a product inventory system with category relationships using JPA and MySQL.

## Prerequisites

- Java 26 or higher
- Maven 3.6+
- MySQL Server


## Technologies

- Java 26
- Spring Boot 4.1.0
- Spring Data JPA
- Hibernate 7.4.1
- MySQL
- Maven

## Installation

1. Clone the repository:

git clone https://github.com/guillesr94/stock-management-api.git
cd stock-management-api

2. Configure the database in `src/main/resources/application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/stock_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

3. Build and run:

mvn clean install
mvn spring-boot:run

The API will be available at http://localhost:8080

## API Endpoints

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /product | Get all products |
| GET | /product/{id} | Get product by ID |
| POST | /product | Create a new product |
| PUT | /product/{id} | Update a product |
| DELETE | /product/{id} | Delete a product |

### Categories

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /category | Get all categories |
| GET | /category/{id} | Get category by ID |
| POST | /category | Create a new category |
| PUT | /category/{id} | Update a category |
| DELETE | /category/{id} | Delete a category |

