# Approval Service

This is the Approval Service for the Idea Management Platform. It consumes `idea-created` events from Kafka, stores approval records, and provides endpoints for admins to approve or reject ideas.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - MySQL
   - Kafka
   - Zookeeper
   - Eureka Server running
   - Idea Service running

2. **Database Setup:**
   - Create a database named `approval_db`.
   - Create a table named `approvals` with the following schema:
     ```sql
     CREATE TABLE approvals (
         id BIGINT AUTO_INCREMENT PRIMARY KEY,
         idea_id BIGINT NOT NULL,
         status VARCHAR(255) NOT NULL
     );
     ```

3. **Build the project:**
   ```bash
   mvn clean install
   ```

4. **Run the application:**
   ```bash
   java -jar target/approval-service-0.0.1-SNAPSHOT.jar
   ```

The Approval Service will be accessible at http://localhost:8083.
