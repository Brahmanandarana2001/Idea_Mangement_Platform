# Auth Service

This is the Auth Service for the Idea Management Platform. It handles user registration and login.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - MySQL
   - Eureka Server running

2. **Database Setup:**
   - Create a database named `auth_db`.
   - Create a table named `users` with the following schema:
     ```sql
     CREATE TABLE users (
         id BIGINT AUTO_INCREMENT PRIMARY KEY,
         full_name VARCHAR(255) NOT NULL,
         email VARCHAR(255) NOT NULL UNIQUE,
         password VARCHAR(255) NOT NULL,
         role VARCHAR(255) NOT NULL
     );
     ```

3. **Build the project:**
   ```bash
   mvn clean install
   ```

4. **Run the application:**
   ```bash
   java -jar target/auth-service-0.0.1-SNAPSHOT.jar
   ```

The Auth Service will be accessible at http://localhost:8081.
