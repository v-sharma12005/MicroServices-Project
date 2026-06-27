# 🚀 Spring Boot Microservices Quiz Application

A production-style **Spring Boot Microservices** project demonstrating service decomposition, service discovery, inter-service communication, and API Gateway using the Spring Cloud ecosystem.

## 📌 Architecture

```
                    Client / Postman
                           │
                           ▼
                  API Gateway (8084)
                           │
          ┌────────────────┴────────────────┐
          │                                 │
          ▼                                 ▼
    Quiz Service (8081)             Question Service (8083)
          │                                 │
          └──────────────┬──────────────────┘
                         ▼
                 Eureka Service Registry
                        (8761)

                    MySQL Database
```

---

## ✨ Features

* Microservices Architecture
* Service Discovery using Eureka Server
* API Gateway for routing requests
* Inter-service communication using OpenFeign
* Client-side Load Balancing
* RESTful APIs
* Spring Data JPA with MySQL
* Layered Architecture (Controller → Service → Repository)
* Maven-based project structure
* Easily extensible for Docker & Kubernetes deployment

---

## 🛠 Tech Stack

* Java 21
* Spring Boot
* Spring Cloud
* Spring Cloud Gateway
* Eureka Server
* OpenFeign
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok

---

## 📂 Project Structure

```
MicroserviceYT/
│
├── ServiceRegistry
│
├── ApiGateway
│
├── QuizService
│
├── QuestionService
│
└── README.md
```

---

# ⚙️ Microservices

## 1️⃣ Eureka Service Registry

Responsible for service registration and discovery.

Runs on:

```
http://localhost:8761
```

---

## 2️⃣ Quiz Service

Provides Quiz APIs.

### Endpoints

```
GET /quiz

GET /quiz/{id}

POST /quiz
```

Runs on

```
http://localhost:8081
```

---

## 3️⃣ Question Service

Provides Question APIs.

### Endpoints

```
GET /question

GET /question/{id}

GET /question/quiz/{quizId}

POST /question
```

Runs on

```
http://localhost:8083
```

---

## 4️⃣ API Gateway

Acts as the single entry point to all microservices.

Runs on

```
http://localhost:8084
```

Example:

```
GET http://localhost:8084/quiz

GET http://localhost:8084/question
```

---

# 🔄 Inter-Service Communication

The Quiz Service communicates with the Question Service using **Spring Cloud OpenFeign**.

```
Quiz Service
      │
      ▼
OpenFeign Client
      │
      ▼
Question Service
```

---

# 📦 Database

MySQL is used as the persistence layer.

Tables

* quiz
* question

Spring Data JPA automatically creates and updates the schema.

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/v-sharma12005/MicroServices-Project.git
```

```
cd MicroServices-Project
```

---

## Configure Database

Create a MySQL database:

```sql
CREATE DATABASE micro_yt;
```

Update each service's `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/micro_yt
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## Run Services

Start the applications in the following order:

1. ServiceRegistry
2. QuestionService
3. QuizService
4. ApiGateway

---

## Verify

Eureka Dashboard

```
http://localhost:8761
```

API Gateway

```
http://localhost:8084
```

---

# 📚 Concepts Covered

* Microservices Architecture
* REST APIs
* Dependency Injection
* Spring Data JPA
* Hibernate
* Service Discovery
* API Gateway
* OpenFeign
* Load Balancing
* Maven
* Layered Architecture

---

# 🚀 Future Enhancements

* Spring Cloud Config Server
* Resilience4j Circuit Breaker
* Centralized Logging
* Distributed Tracing
* Docker
* Docker Compose
* Kubernetes
* Jenkins CI/CD
* AWS Deployment

---

# 👨‍💻 Author

**Vishnu Sharma**

GitHub: https://github.com/v-sharma12005

---

⭐ If you found this project useful, don't forget to **Star** the repository!
