# 🏋️‍♂️ Fitness Management System (Spring Boot)

A Spring Boot backend project for managing **user fitness data**, including user details, goals, progress, and fee tracking.  
This project uses **Spring Boot, Spring Data JPA, MySQL, and Lombok** to demonstrate a layered architecture with DTOs, Services, BO, Repositories, and Controllers.

---

## 🚀 Features
- User CRUD operations (Create, Read, Update, Delete)
- DTO ↔ Entity conversion using BO layer
- Exception handling with custom exceptions
- Unified API responses with `ResponseObject`
- RESTful APIs exposed via Spring Boot
- MySQL database integration
- Lombok for boilerplate code reduction

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Postman** (for testing)

---

## 📂 Project Structure
com.fitness
├── bo
│ └── UserDataBO.java
├── dto
│ └── UserDataDTO.java
├── entity
│ └── UserData.java
├── exception
│ └── UserNotFoundException.java
├── repository
│ └── UserDataRepository.java
├── responseobject
│ └── ResponseObject.java
├── rest
│ └── UserDataController.java
├── service
│ └── UserDataService.java
└── FitnessBackendApplication.java

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/<your-username>/fitness-backend.git
cd fitness-backend

