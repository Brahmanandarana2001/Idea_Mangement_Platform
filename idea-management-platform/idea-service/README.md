# Idea Service

This is the Idea Service for the Idea Management Platform. It handles the creation, retrieval, updating, and deletion of ideas.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - MySQL
   - Kafka
   - Zookeeper
   - Eureka Server running

2. **Database Setup:**
   - Create a database named `idea_db`.
   - Create a table named `ideas` with the following schema:
     ```sql
     CREATE TABLE ideas (
         id BIGINT AUTO_INCREMENT PRIMARY KEY,
         title VARCHAR(255) NOT NULL,
         description TEXT NOT NULL,
         created_by VARCHAR(255) NOT NULL,
         status VARCHAR(255) NOT NULL
     );
     ```

3. **Kafka Setup:**
   - Create a Kafka topic named `idea-created`.

4. **Build the project:**
   ```bash
   mvn clean install
   ```

5. **Run the application:**
   ```bash
   java -jar target/idea-service-0.0.1-SNAPSHOT.jar
   ```

The Idea Service will be accessible at http://localhost:8082.
