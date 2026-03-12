# Product Catalog API

Simple REST API for managing products and producers. The application
allows creating, updating, listing, and deleting products along with
dynamic product attributes.

The project was built using Java and Spring Boot with a focus on clean
architecture and maintainable code structure.

## Tech stack

-   Java 21
-   Spring Boot
-   Spring Data JPA
-   PostgreSQL / H2
-   Liquibase
-   Maven

## Features

-   Create products and assign them to producers
-   Update product information and attributes
-   Delete products
-   List products with pagination
-   Filter products by producer or name
-   Dynamic product attributes
-   Database schema managed by Liquibase

## Project structure

The project follows a layered architecture separating domain logic,
application use cases, and infrastructure concerns.

src/main/java/com/wierzbadev/demo/product

application
Contains application use cases and DTOs. This layer orchestrates domain
operations.

-   producer -- use cases related to producers (create, update, select)
-   product -- use cases related to products (create, search, select)
-   dto -- data transfer objects returned by the API

domain
Contains the core business model and repository interfaces.

-   entities: Product, Producer, ProductAttribute
-   value objects: ProductId, ProductName, AttributeName, etc.
-   repository interfaces used by the application layer

infrastructure
Technical implementation details.

-   entity -- JPA entities mapped to the database
-   persistence -- Spring Data JPA repositories and implementations
-   mapper -- mapping between domain models and persistence entities
-   rest -- REST controllers and request objects
-   exceptionhandler -- global exception handling

resources

-   db/changelog -- Liquibase database migrations
-   application.yml -- application configuration

## Requirements

-   Java 21
-   Maven 3.9+

## How to run

### 1. Clone the repository

git clone `https://github.com/WierzbaDev/product-catalog-api.git`
cd product-catalog-api

### 2. Run the application

Using Maven:

./mvnw spring-boot:run

or

mvn spring-boot:run

The application will start on:

http://localhost:8080

### 3. Database

The database schema is managed using Liquibase migrations located in:

src/main/resources/db/changelog

Liquibase automatically applies migrations when the application starts.

## Example endpoints

Create producer

POST /producers

Create product

POST /products

List products

GET /products?page=0&size=10

Filter products

GET /products?producerId={id}

Delete product

DELETE /products/{id}
