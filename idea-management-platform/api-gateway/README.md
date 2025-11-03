# API Gateway

This is the API Gateway for the Idea Management Platform. It uses Spring Cloud Gateway to route requests to the appropriate microservices. It also includes a JWT validation filter to secure the endpoints.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - Eureka Server running

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   java -jar target/api-gateway-0.0.1-SNAPSHOT.jar
   ```

The API Gateway will be accessible at http://localhost:8080.
