# 🔐 User Management System

A secure and scalable **User Management System** developed using Java, Spring Boot 4.x, Spring Security, JWT Authentication, and MySQL.

This project demonstrates RESTful API development, user and role management, secure password hashing, JWT-based authentication, and Role-Based Access Control (RBAC).

## 🚀 Technologies Used

| Technology      | Purpose                    |
| --------------- | -------------------------- |
| Java 21         | Backend Programming        |
| Spring Boot 4.x | Backend Framework          |
| Spring Web MVC  | REST API Development       |
| Spring Data JPA | Database Operations        |
| Spring Security | Application Security       |
| JWT (JJWT)      | Token-Based Authentication |
| BCrypt          | Password Hashing           |
| MySQL           | Relational Database        |
| Maven           | Dependency Management      |
| Postman         | API Testing                |
| IntelliJ IDEA   | Development Environment    |

## ✨ Implemented Features

### 1. User Management

- Create new users.
- Retrieve all users.
- Retrieve users by ID.
- Update user information.
- Delete users.
- Prevent duplicate email registration.
- Assign multiple roles to a user.

### 2. Role Management

- Admin Role
- Manager Role
- User Role
- Many-to-Many relationship between Users and Roles.
- Automatic initialization of default roles.

### 3. JWT Authentication

- Secure login using email and password.
- Generate JWT access tokens.
- Validate JWT tokens.
- Token expiration handling.
- Stateless authentication using Spring Security.
- BCrypt password hashing.

### 4. Role-Based Access Control (RBAC)

Different users have different permissions.

| Role    | Permissions                                         |
| ------- | --------------------------------------------------- |
| ADMIN   | Create, view, update, delete users and assign roles |
| MANAGER | Manager-level API access                            |
| USER    | Authenticated user API access                       |

### 5. Validation & Exception Handling

- Email format validation.
- Password minimum length validation (8 characters).
- Duplicate email handling.
- Resource not found handling.
- Invalid JWT token handling.
- Unauthorized access handling.
- Global exception handling using `@RestControllerAdvice`.

## 🏗️ Project Architecture

The application follows a layered architecture.

```text
user-management-system/
│
├── config/
│   ├── SecurityConfig.java
│   ├── PasswordConfig.java
│   └── DataInitializer.java
│
├── controller/
│   ├── AdminController.java
│   └── AuthController.java
│
├── dto/
│   ├── LoginRequest.java
│   ├── AuthResponse.java
│   ├── CreateUserRequest.java
│   ├── UpdateUserRequest.java
│   ├── AssignRolesRequest.java
│   └── UserResponse.java
│
├── entity/
│   ├── User.java
│   └── Role.java
│
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── DuplicateResourceException.java
│
├── repository/
│   ├── UserRepository.java
│   └── RoleRepository.java
│
├── security/
│   ├── JwtAuthFilter.java
│   └── CustomUserDetailsService.java
│
└── service/
    ├── UserService.java
    ├── RoleService.java
    ├── AuthService.java
    └── JwtService.java
```

## 🗄️ Database Design

The project uses MySQL as its relational database.

### User Table

| Column   | Description            |
| -------- | ---------------------- |
| id       | Primary Key            |
| name     | User Name              |
| email    | Unique Email           |
| password | BCrypt Hashed Password |

### Role Table

| Column | Description |
| ------ | ----------- |
| id     | Primary Key |
| name   | Role Name   |

### User_Roles Table

This is the junction table used to maintain the Many-to-Many relationship between Users and Roles.

**Database Relationships:**

- One user can have multiple roles.
- One role can be assigned to multiple users.

## 🔗 REST API Endpoints

### Authentication API

| HTTP Method | Endpoint          | Description                   |
| ----------- | ----------------- | ----------------------------- |
| POST        | `/api/auth/login` | User Login and JWT Generation |

### Admin APIs

All Admin APIs require a valid JWT with the `ROLE_ADMIN` authority.

| HTTP Method | Endpoint                      | Description    |
| ----------- | ----------------------------- | -------------- |
| POST        | `/api/admin/users`            | Create User    |
| GET         | `/api/admin/users`            | Get All Users  |
| GET         | `/api/admin/users/{id}`       | Get User By ID |
| PUT         | `/api/admin/users/{id}`       | Update User    |
| DELETE      | `/api/admin/users/{id}`       | Delete User    |
| PUT         | `/api/admin/users/{id}/roles` | Assign Roles   |

## 🔑 JWT Authentication Workflow

1. User submits login credentials.
2. Spring Security authenticates the user.
3. Application generates a JWT access token.
4. Client receives the token.
5. Client sends the token in the Authorization header.
6. JWT filter validates the token.
7. Spring Security checks the user's roles.
8. Authorized requests are processed.

**Authorization Header Example:**

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

## ⚙️ Installation & Setup

Follow these steps to run the project locally.

### Prerequisites

- Java 21 or later
- MySQL Server
- Maven
- IntelliJ IDEA or Eclipse
- Postman

### Step 1: Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/user-management-system.git
```

### Step 2: Open Project

Open the project in IntelliJ IDEA.

### Step 3: Create MySQL Database

Execute the following SQL command:

```sql
CREATE DATABASE user_management_db;
```

### Step 4: Configure Database

Update `src/main/resources/application.properties`.

```properties
spring.application.name=user-management-system

server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/user_management_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

app.jwt.secret=${JWT_SECRET}
app.jwt.expiration=86400000

app.bootstrap-admin.name=${BOOTSTRAP_ADMIN_NAME:}
app.bootstrap-admin.email=${BOOTSTRAP_ADMIN_EMAIL:}
app.bootstrap-admin.password=${BOOTSTRAP_ADMIN_PASSWORD:}
```

### Step 5: Configure Environment Variables

Set your JWT secret and initial Admin credentials using environment variables.

Example PowerShell configuration:

```powershell
$env:JWT_SECRET="YOUR_BASE64_ENCODED_SECRET"

$env:BOOTSTRAP_ADMIN_NAME="System Admin"

$env:BOOTSTRAP_ADMIN_EMAIL="admin@gmail.com"

$env:BOOTSTRAP_ADMIN_PASSWORD="YOUR_STRONG_PASSWORD"
```

Never commit real credentials or JWT secrets to GitHub.

### Step 6: Run Application

Run the main class:

```text
UserManagementApplication.java
```

Application will start at:

```text
http://localhost:8080
```

## 🧪 API Testing

All implemented APIs can be tested using Postman.

### Login Request

**POST** `/api/auth/login`

Request Body:

```json
{
    "email": "admin@gmail.com",
    "password": "YOUR_ADMIN_PASSWORD"
}
```

After successful login, copy the JWT access token.

Use the token in Postman:

Authorization → Bearer Token → Paste JWT Token.

## 📊 HTTP Status Codes

| Status Code | Description  |
| ----------- | ------------ |
| 200         | OK           |
| 201         | Created      |
| 204         | No Content   |
| 400         | Bad Request  |
| 401         | Unauthorized |
| 403         | Forbidden    |
| 404         | Not Found    |
| 409         | Conflict     |

## 📌 Project Development Progress

- [x] Phase 1 – Spring Boot Project Setup & MySQL Integration
- [x] Phase 2 – User and Role Management
- [x] Phase 3 – JWT Authentication & Role-Based Access Control
- Phase 4 & Phase 5 In progress
- [ ] Phase 4 – Manager and User Task Management APIs
- [ ] Phase 5 – Final Testing & Improvements

## 🎯 Project Objective

The main objective of this project is to develop a secure RESTful backend application while gaining practical experience with Spring Boot, Spring Security, JWT authentication, relational database design, and enterprise-level backend development practices.

## 👨‍💻 Developer

**Saif Ali**

Java Full-Stack Developer

Interested in Java, Spring Boot, Microservices, REST APIs, and Backend Development.

---

⭐ If you find this project useful, consider giving it a star!
