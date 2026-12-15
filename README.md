# 🌸 Flower Shop Backend

Backend for an online flower shop built with **Java** and **Spring Boot** using a **microservices architecture**.

## 📖 API Documentation

Swagger documentation:

👉 https://flowershop-ruby.vercel.app

```mermaid
graph TD
    A[Client] --> B[API Gateway]
    B -->|/auth/**| E[Auth Service]
    B --> |/flowers/**| C[Product Service]
    B --> |/orders/**| F[Order Service]
    B --> |/users/**| D[User Service]
    style A fill:#667eea,color:white
    style B fill:#764ba2,color:white
    style C fill:#f093fb,color:black
    style E fill:#4facfe,color:black
    style D fill:#6767FF,color:black
    style F fill:#00f2fe,color:black
```
## 🏗️ Architecture

The project follows a **microservices architecture**.

Current services:
- API Gateway
- Eureka Server
- User Service
- Product Service
- Order Service

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA (Hibernate)
- Spring Cloud Gateway
- REST API
- PostgreSQL
- Redis
- Docker & Docker Compose
- AWS S3
- Maven

## 🚀 Features

- User authentication with JWT
- Product catalog
- Advanced product filtering
- Multiple flower types and colors per product
- Order management
- REST API
- Swagger API documentation
- Docker support


