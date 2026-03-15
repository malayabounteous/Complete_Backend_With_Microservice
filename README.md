# Complete Backend With Microservice

A complete backend project built using **Spring Boot Microservices Architecture**.
This project demonstrates how to build scalable distributed systems using **API Gateway, Service Discovery, Authentication, and multiple microservices**.

---

## 🚀 Architecture Overview

This project follows a **Microservices Architecture** where each service is independently deployable and communicates through service discovery.

System Architecture:

Client
⬇
API Gateway
⬇
Service Discovery (Eureka Server)
⬇
Microservices (Orders, Analytics, Services, Auth)

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Cloud
* Spring Security
* JWT Authentication
* Eureka Server (Service Discovery)
* API Gateway
* Maven
* REST APIs

---

## 📂 Project Structure

```
Complete_Backend_With_Microservice
│
├── Eureka-server
│   └── Service discovery server
│
├── apigateway
│   └── Central entry point for all client requests
│
├── auth
│   └── Authentication service using Spring Security + JWT
│
├── orders
│   └── Handles order related operations
│
├── analytics
│   └── Provides analytics related data
│
├── service
│   └── Additional microservice logic
```

---

## ⚙️ Microservices Description

### 1️⃣ Eureka Server

Service registry where all microservices register themselves.

Features:

* Service discovery
* Dynamic service registration
* Load balancing support

---

### 2️⃣ API Gateway

Acts as the **single entry point** for all client requests.

Responsibilities:

* Request routing
* Authentication validation
* Security filtering
* Load balancing

---

### 3️⃣ Auth Service

Handles authentication and authorization.

Features:

* User authentication
* JWT token generation
* Secure endpoints using Spring Security

---

### 4️⃣ Orders Service

Responsible for handling **order related business logic**.

Example features:

* Create orders
* Fetch orders
* Update order status

---

### 5️⃣ Analytics Service

Provides analytics and statistics related to system data.

---

### 6️⃣ Service Module

Additional service layer used by other modules.

---

## ▶️ How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/malayabounteous/Complete_Backend_With_Microservice.git
```

### 2. Start Eureka Server

Navigate to the Eureka server folder and run:

```bash
mvn spring-boot:run
```

### 3. Start API Gateway

```bash
mvn spring-boot:run
```

### 4. Start Microservices

Run the following services individually:

* Auth Service
* Orders Service
* Analytics Service
* Service

---

## 🔐 Authentication Flow

1. User sends login request
2. Auth service validates credentials
3. JWT token is generated
4. Client sends JWT token with each request
5. API Gateway verifies the token before forwarding request

---

## 📡 Microservice Communication

Services communicate using:

* REST APIs
* Service discovery via Eureka

---

## 📈 Future Improvements

* Add Docker support
* Add Kubernetes deployment
* Implement distributed tracing
* Add centralized logging

---

## 👨‍💻 Author

**Malaya Sahu**

GitHub:
https://github.com/malayabounteous

---

## ⭐ If you like this project

Give it a **star ⭐ on GitHub** to support the project.
