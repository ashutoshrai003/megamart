# MegaMart - Full Stack E-Commerce Platform

MegaMart is a Full Stack E-Commerce application developed using Spring Boot, Spring Security, JWT Authentication, MySQL, and Vanilla JavaScript.

The project demonstrates complete backend development with REST APIs, secure authentication, product management, order processing, and an integrated frontend.

---

## Features

- User Registration & Login
- JWT Authentication
- Role Based Authorization
- Product Management
- Category Management
- Product Search & Filter
- Shopping Cart
- Wishlist
- Order Management
- Payment Integration
- Responsive Frontend
- REST APIs
- Sample Product Data Initialization

---

## Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- Maven

### Database

- MySQL

### Frontend

- HTML5
- CSS3
- JavaScript

### Tools

- IntelliJ IDEA
- Postman
- Git
- GitHub

---

## Project Structure

```
megamart
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.megamart
│   │   │       ├── config
│   │   │       ├── controller
│   │   │       ├── dto
│   │   │       ├── entity
│   │   │       ├── exception
│   │   │       ├── payload
│   │   │       ├── repository
│   │   │       ├── security
│   │   │       ├── service
│   │   │       └── util
│   │   │
│   │   └── resources
│   │       ├── static
│   │       └── application.properties
│
└── pom.xml
```

---

## Installation

### Clone Repository

```bash
git clone https://github.com/ashutoshrai003/megamart.git
```

### Open Project

Open the project in IntelliJ IDEA.

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/megamart
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Run Project

Run

```
MegamartApplication.java
```

Application starts on

```
http://localhost:8080
```

---

## Authentication

- Register
- Login
- JWT Token Generation
- Secure APIs

---

## Main Modules

- Authentication
- Products
- Categories
- Cart
- Wishlist
- Orders
- Payments

---

## API Testing

REST APIs can be tested using Postman.

---

## Future Improvements

- Razorpay Payment Gateway
- Email Verification
- Product Reviews
- Admin Dashboard
- Image Upload
- Docker Deployment
- Cloud Deployment

---

## Author

**Ashutosh Kumar Rai**

GitHub:
https://github.com/ashutoshrai003

LinkedIn:
https://linkedin.com/in/ashutosh3835