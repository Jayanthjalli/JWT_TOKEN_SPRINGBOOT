# 🔐 JWT Authentication & Authorization using Spring Boot

## 📌 Project Overview

This project demonstrates the implementation of **JWT (JSON Web Token) based Authentication and Authorization using Spring Boot, Spring Security, and MySQL**.

The application provides a secure authentication mechanism where users can register and log in using their credentials. After successful login, the application generates a JWT token that can be used to access protected REST APIs.

It integrates Spring Security with JWT authentication, BCrypt password encryption, Spring Data JPA, and MySQL database connectivity.

The main objective of this project is to understand how stateless authentication works and how JWT tokens can be used to secure REST APIs without maintaining traditional server-side login sessions.

## 🎯 Project Objectives

- Implement user registration and login functionality.
- Understand JWT-based authentication.
- Generate JWT tokens after successful login.
- Validate JWT tokens for protected API requests.
- Implement Spring Security configuration.
- Encrypt passwords using BCryptPasswordEncoder.
- Integrate Spring Boot with MySQL.
- Perform database operations using Spring Data JPA.
- Implement custom JWT authentication filters.
- Secure REST APIs using token-based authentication.

## ✨ Key Features

### 1. User Registration

- Register new users.
- Accept username and password.
- Encrypt passwords using BCrypt.
- Assign the default role `ROLE_USER`.
- Store registered user information in MySQL.
- Save user details using Spring Data JPA.

### 2. User Login

- Authenticate users using username and password.
- Retrieve user information from the database.
- Verify passwords using BCryptPasswordEncoder.
- Generate JWT tokens after successful authentication.
- Return the generated token to the client.

### 3. JWT Token Generation

- Generate JWT tokens using the JJWT library.
- Include username as the token subject.
- Set token creation time.
- Configure token expiration time.
- Sign tokens using an HMAC secret key.

**Token Expiration:** 1 Hour.

### 4. JWT Token Validation

- Extract JWT tokens from HTTP Authorization headers.
- Validate token signatures.
- Check token expiration.
- Extract username from the token.
- Authenticate users using Spring Security.
- Reject invalid or expired tokens.

### 5. Spring Security Integration

- Configure Spring Security using SecurityFilterChain.
- Disable CSRF for the stateless REST API configuration.
- Allow public access to authentication endpoints.
- Protect other API endpoints.
- Integrate a custom JWT authentication filter.
- Use BCrypt password encoding.

### 6. Database Integration

- Connect Spring Boot with MySQL.
- Store user information in a relational database.
- Perform database operations using Spring Data JPA.
- Retrieve users using username.
- Automatically manage database table structure using Hibernate.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Security | Authentication and security |
| Spring Data JPA | Database operations |
| Hibernate | ORM framework |
| JWT | Token-based authentication |
| JJWT 0.12.7 | JWT generation and validation |
| MySQL | Relational database |
| BCrypt | Password encryption |
| Maven | Dependency management |
| REST API | Client-server communication |
| Eclipse IDE | Development environment |

## 🏗️ Project Architecture

The application follows a layered architecture.

             Client / Postman
                    |
                    |
                    ▼
              REST Controller
                    |
           ┌────────┴────────┐
           |                 |
           ▼                 ▼
       AuthController    TestController
           |
           ▼
       UserRepository
           |
           ▼
        MySQL DB


       JWT Authentication Flow

             Client Request
                    |
                    ▼
           Authorization Header
                    |
                    ▼
               JwtFilter
                    |
                    ▼
             JwtUtil Class
                    |
             Validate Token
                    |
                    ▼
       CustomUserDetailsService
                    |
                    ▼
          SecurityContextHolder
                    |
                    ▼
           Protected REST API


### Architecture Components

**1. Controller Layer**

Handles incoming HTTP requests and authentication operations.

- AuthController.java
- TestController.java

**2. Repository Layer**

Communicates with the database using Spring Data JPA.

- UserRepository.java

**3. Service Layer**

Contains authentication-related services and JWT filtering logic.

- CustomUserDetailsService.java
- JwtFilter.java

**4. Utility Layer**

Handles JWT token generation, validation, and username extraction.

- JwtUtil.java

**5. Configuration Layer**

Configures Spring Security and password encoding.

- SecurityConfig.java

**6. Entity Layer**

Represents the user database table.

- User.java


## 📂 Project Structure

JWT_TOKEN_SPRINGBOOT/
│
└── Securtity_JWT_DB_COMBINED/
    │
    ├── src/
    │   ├── main/
    │   │   │
    │   │   ├── java/
    │   │   │   └── com/example/
    │   │   │       └── Securtity_JWT_DB_COMBINED/
    │   │   │           │
    │   │   │           ├── Controller/
    │   │   │           │   ├── AuthController.java
    │   │   │           │   └── TestController.java
    │   │   │           │
    │   │   │           ├── Repository/
    │   │   │           │   └── UserRepository.java
    │   │   │           │
    │   │   │           ├── Service/
    │   │   │           │   ├── CustomUserDetailsService.java
    │   │   │           │   └── JwtFilter.java
    │   │   │           │
    │   │   │           ├── Util/
    │   │   │           │   └── JwtUtil.java
    │   │   │           │
    │   │   │           ├── config/
    │   │   │           │   └── SecurityConfig.java
    │   │   │           │
    │   │   │           ├── entity/
    │   │   │           │   └── User.java
    │   │   │           │
    │   │   │           └── SecurtityJwtDbCombinedApplication.java
    │   │   │
    │   │   └── resources/
    │   │       └── application.properties
    │   │
    │   └── test/
    │       └── java/
    │           └── ApplicationTests.java
    │
    ├── .mvn/
    ├── mvnw
    ├── mvnw.cmd
    └── pom.xml

---

## 🔄 JWT Authentication Workflow

The application implements the following authentication process.

### Step 1: User Registration

The user sends registration details through the registration API.

```http
POST /auth/register
```

The application:
1. Receives username and password.
2. Encrypts the password using BCrypt.
3. Assigns the default role `ROLE_USER`.
4. Saves the user information in MySQL.

### Step 2: User Login

The user submits login credentials.

```http
POST /auth/login
```

The application:
1. Retrieves the user from MySQL.
2. Compares the entered password with the stored BCrypt password.
3. Generates a JWT token if the credentials match.
4. Returns the token to the client.

### Step 3: JWT Token Generation

The `JwtUtil.java` class generates a JWT token containing:

- Subject: Username
- Issued At: Token creation timestamp
- Expiration: One hour
- Signature: HMAC-based signing key

### Step 4: Access Protected APIs

The client sends the generated token in the Authorization header.

```http
Authorization: Bearer <JWT_TOKEN>
```

### Step 5: JWT Validation

The `JwtFilter.java` class:

1. Reads the Authorization header.
2. Extracts the JWT token.
3. Validates the token using JwtUtil.
4. Extracts the username.
5. Loads user details from the database.
6. Creates an authenticated SecurityContext.

### Step 6: Access Granted

After successful authentication, the client can access protected API endpoints.

---

## 🗄️ Database Configuration

**Database Name:** `securitydb`

**Database Type:** MySQL

**Entity Class:** `User.java`

**Table Name:** `DbJWtSecure`

### Database Fields

| Field | Data Type | Description |
|---|---|---|
| id | Long | Primary key, auto-generated |
| username | String | Registered username |
| password | String | BCrypt encrypted password |
| role | String | User role |

### Database Connection

Database configuration is maintained in:

`src/main/resources/application.properties`

Example configuration:

```properties
spring.application.name=Securtity_JWT_DB_COMBINED

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/securitydb
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=9999
```

Hibernate automatically updates the entity-based database schema using `ddl-auto=update`.

---

## 🔗 REST API Endpoints

The project currently provides the following endpoints.

| HTTP Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/auth/register` | Register a new user | Public |
| POST | `/auth/login` | Authenticate user and generate JWT | Public |
| GET | `/user` | User test API | Authenticated |
| GET | `/admin` | Admin test API | Authenticated |

**Base URL:**

```text
http://localhost:9999
```

## 🧪 API Testing Using Postman

### 1. Register User

**Request:**

```http
POST http://localhost:9999/auth/register
```

**Body → raw → JSON**

```json
{
    "username": "jayanth",
    "password": "12345"
}
```

**Expected Response:**

```text
User registered successfully
```

### 2. Login User

**Request:**

```http
POST http://localhost:9999/auth/login
```

**Body → raw → JSON**

```json
{
    "username": "jayanth",
    "password": "12345"
}
```

**Expected Response:**

A JWT token string.

```text
eyJhbGciOiJIUzI1NiJ9...
```

### 3. Access User API

**Request:**

```http
GET http://localhost:9999/user
```

**Headers:**

```http
Authorization: Bearer <JWT_TOKEN>
```

**Expected Response:**

```text
User API Accessed
```

### 4. Access Admin API

**Request:**

```http
GET http://localhost:9999/admin
```

**Headers:**

```http
Authorization: Bearer <JWT_TOKEN>
```

**Expected Response:**

```text
Admin API Accessed
```

Note: The current SecurityConfig requires authentication for both `/user` and `/admin`, but does not yet enforce separate USER and ADMIN role permissions.

---

## 🔑 Important Classes and Their Responsibilities

| Class | Responsibility |
|---|---|
| AuthController | User registration and login |
| TestController | User and admin test APIs |
| UserRepository | Database operations |
| User | User entity and database mapping |
| JwtUtil | JWT generation, validation and extraction |
| JwtFilter | Intercepts requests and validates JWT |
| CustomUserDetailsService | Loads user details from database |
| SecurityConfig | Configures Spring Security |
| Main Application Class | Starts Spring Boot application |

---

## ⚙️ Installation and Setup

### Prerequisites

Install the following:

- Java JDK 25
- Eclipse IDE / IntelliJ IDEA
- Spring Boot
- MySQL Server
- MySQL Workbench
- Postman
- Maven

### Step 1: Clone the Repository

```bash
git clone <your-github-repository-url>
```

### Step 2: Open the Project

1. Open Eclipse or IntelliJ IDEA.
2. Import the project as an existing Maven project.
3. Navigate to `Securtity_JWT_DB_COMBINED`.
4. Wait for Maven dependencies to download.

### Step 3: Create MySQL Database

Execute the following query in MySQL Workbench:

```sql
CREATE DATABASE securitydb;
```

### Step 4: Configure Database Connection

Open:

```text
src/main/resources/application.properties
```

Update your MySQL username and password.

### Step 5: Run the Application

Execute the main Spring Boot application class:

```text
SecurtityJwtDbCombinedApplication.java
```

Alternatively, use Maven:

```bash
mvn spring-boot:run
```

### Step 6: Verify Application

The application runs on:

```text
http://localhost:9999
```

Use Postman to test registration, login, and protected endpoints.

---

## 🔒 Security Features

The project demonstrates the following security concepts:

- JWT-based authentication.
- Stateless token-based API access.
- BCrypt password hashing.
- Custom authentication filter.
- JWT signature validation.
- Token expiration validation.
- Spring Security integration.
- Database-backed user authentication.
- Authorization header validation.

---

## 🎓 Important Concepts Learned

Through this project, I practiced:

1. Spring Boot application development.
2. REST API creation.
3. Spring Security configuration.
4. JWT token generation.
5. JWT token validation.
6. Authentication and authorization concepts.
7. BCrypt password encryption.
8. Spring Data JPA.
9. MySQL database integration.
10. Custom OncePerRequestFilter implementation.
11. UserDetailsService implementation.
12. SecurityContextHolder.
13. Maven dependency management.
14. API testing using Postman.

---

## 🚀 Future Enhancements

- Implement separate ADMIN and USER role-based authorization.
- Add refresh token functionality.
- Add token revocation and logout functionality.
- Improve exception handling.
- Add validation for registration and login requests.
- Add duplicate username validation.
- Implement global exception handling.
- Move JWT secret and database credentials into environment variables.
- Add unit and integration tests.
- Implement Swagger/OpenAPI documentation.
- Add user profile management.

---

## 👨‍💻 Author

**Jayanth Jalli**

Aspiring Java Backend Developer

**Technologies:** Java | Spring Boot | Spring Security | JWT | MySQL | REST API


---

## ⭐ Support

If you find this project useful, consider giving the repository a star!

**Happy Coding! 💻**

*Learn. Build. Secure. Grow.*
