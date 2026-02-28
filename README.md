# Taste of Tradition 🍲
### Online Marketplace for Traditional Indian Food

Taste of Tradition is a robust, full-stack web application built with **Spring Boot 3** and **Java 17**. It connects local home chefs (Sellers) with people looking for authentic, traditional, and religiously appropriate (Jain, Halal, Festive) Indian food.

---

## 🏗️ Technical Architecture
The backend follows a **Professional Feature-Based Architecture**, ensuring high maintainability and scalability.

- **Stack**: Java 17, Spring Boot 3, Spring Security, JWT, JPA, MySQL/H2.
- **Security**: Stateless authentication using JSON Web Tokens (JWT) with Role-Based Access Control (RBAC).
- **Design Pattern**: Controller-Service-Repository pattern grouped by Feature Modules.

## 📂 Project Structure
```text
Taste of Tradition/
├── docs/                   # Architecture & Implementation Guides
├── src/main/java/.../
│   ├── auth/               # Security, User Registration & Login
│   ├── catalog/            # Categories and Food Management
│   ├── order/              # Order Processing & History
│   ├── cart/               # Buyer Shopping Cart
│   └── common/             # Shared utilities & Base classes
├── src/main/resources/
│   ├── static/             # Professional Frontend Assets (HTML/CSS/JS)
│   └── application.properties
└── pom.xml                 # Maven Dependency Management
```

## 🚀 Getting Started
1. **Prerequisites**: Java 17+ and Maven.
2. **Build**: `mvn clean install`
3. **Run**: `mvn spring-boot:run`
4. **Access**: `http://localhost:8081`

---

## 👩‍💻 Developer Contacts
*Developed using Antigravity IDE*
