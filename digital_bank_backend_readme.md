# 🏦 Digital Bank Backend (Spring Boot)

## 📌 Project Overview
This project is a **Digital Bank backend application** built using **Spring Boot**. The goal is to understand and implement **real-world backend architecture** step by step, starting from basics and gradually moving towards **production-ready microservice design**.

This project is intentionally built in **baby steps**, so that beginners can clearly understand:
- How a request flows through the system
- Why each layer exists
- How databases evolve from dev → prod
- How Docker fits into the picture

---

## 🧠 High-Level Architecture (Mental Model)

> **Controller bolta hai → Service sochta hai → Repository data laata hai → Database store karta hai**

Client (Postman / Frontend) communicates with the system via **REST APIs**. The Spring Boot application processes requests using layered architecture and stores data in a database.

---

## 🧩 Project Structure

```
src/main/java/com.digitalbank
│
├── controller        → REST API layer
├── service           → Business logic
├── repository        → Database access (JPA)
├── model             → Entities & Enums
├── exception         → Global exception handling
├── DigitalBankApplication.java
│
src/main/resources
├── application.properties
└── db/migration      → Flyway migrations (future)
```

---

## 🔁 End-to-End Request Flow

### Example: Create Account

```
Client (POST /api/v1/accounts)
   ↓
Controller (@RestController)
   ↓
Validation (@Valid, @NotNull, etc.)
   ↓
Service (@Service)
   ↓
Repository (JpaRepository)
   ↓
Database (H2 / PostgreSQL)
```
[..](..)
Response flows back in **reverse order**.
[.gitignore](.gitignore)
---

## 🧱 Layer-by-Layer Explanation (Baby Steps)

### 1️⃣ Controller Layer (`@RestController`)
**Responsibility:**
- Accept HTTP requests
- Validate input
- Call service methods
- Return response

**Important:**
- No business logic
- No database access

Example endpoints:
- `POST /api/v1/accounts`
- `GET /api/v1/accounts`
- `GET /api/v1/accounts/{id}`

---

### 2️⃣ Validation Layer (`jakarta.validation`)
**Purpose:** Prevent bad data from entering the system.

Common annotations used:
- `@NotBlank` → name cannot be empty
- `@NotNull` → balance is mandatory
- `@Min(0)` → balance cannot be negative

Validation happens **before** service logic.

---

### 3️⃣ Service Layer (`@Service`)
**This is the brain of the application.**

**Responsibilities:**
- Apply business rules
- Set default values
- Coordinate repositories

Example logic:
- Default `AccountType = SAVINGS`
- Handle updates & versioning

Service does **not**:
- Know about HTTP
- Write SQL

---

### 4️⃣ Repository Layer (`@Repository`)
**Purpose:** Database interaction.

Using Spring Data JPA:
```java
public interface AccountRepository extends JpaRepository<Account, Long>
```

Provides:
- `save()`
- `findAll()`
- `findById()`

No SQL required for basic CRUD.

---

### 5️⃣ Entity Layer (`@Entity`)
Entities represent **database tables**.

`Account` entity contains:
- `id` (Primary Key)
- `name`
- `balance`
- `accountType` (Enum)
- `createdAt`
- `version` (Optimistic locking)

Important concepts:
- `@Enumerated(EnumType.STRING)` for enums
- `@Version` for concurrency control
- `@PrePersist` for auto timestamps

---

### 6️⃣ Enum (`AccountType`)
Used to avoid magic strings and enforce valid values.

Example:
```java
SAVINGS
CURRENT
```

Enum is placed in `model` package as a **separate file**.

---

### 7️⃣ Exception Handling (`@ControllerAdvice`)
Centralized error handling.

Purpose:
- Clean error responses
- No try/catch in controllers

Examples:
- Account not found
- Validation failures

---

## 🗄️ Database Strategy

### Phase 1️⃣ – H2 (Development)
- In-memory database
- Fast & lightweight
- Used for learning and debugging

⚠️ Data is lost when app stops (expected behavior)

---

### Phase 2️⃣ – PostgreSQL (Production)
- Persistent database
- Real-world usage
- Handles concurrency and scale

Switching databases requires **only config change**, not code change.

---

### Phase 3️⃣ – Flyway (Schema Migration)
Used to manage database versions.

Example:
```
V1__create_account_table.sql
```

Benefits:
- Versioned DB schema
- Safe upgrades
- Same structure across environments

---

## 🐳 Docker – When & Why

### Current Stage
- Docker is **not actively used**
- Application runs locally

### Future Usage
- PostgreSQL container
- Spring Boot container
- Docker Compose for orchestration

Docker ensures:
- Same environment everywhere
- Easy deployment

---

## 🎯 Final Deployment Vision

### Local Development
- Spring Boot
- H2 Database

### Production Ready
- Spring Boot (Docker container)
- PostgreSQL (Docker container)
- Flyway migrations
- Clean REST APIs

---

## ✅ What This Project Teaches

- Spring Boot fundamentals
- Layered architecture
- REST API design
- JPA & Hibernate
- Database evolution
- Real-world backend thinking

This project builds a **strong foundation** for:
- Microservices
- System design
- Backend interviews

---

## 💡 Final Note

> **Strong backend systems are built step by step, not in one shot.**

This project focuses on **clarity over shortcuts** so that concepts stay forever.
