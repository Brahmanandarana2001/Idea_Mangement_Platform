# Vote Comment Service

This is the Vote Comment Service for the Idea Management Platform. It manages upvotes and comments for ideas, and uses Redis to track trending ideas.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - MySQL
   - Redis
   - Eureka Server running

2. **Database Setup:**
   - Create a database named `vote_comment_db`.
   - Create tables named `votes` and `comments` with the following schemas:
     ```sql
     CREATE TABLE votes (
         id BIGINT AUTO_INCREMENT PRIMARY KEY,
         idea_id BIGINT NOT NULL,
         user_id VARCHAR(255) NOT NULL,
         value INT NOT NULL
     );

     CREATE TABLE comments (
         id BIGINT AUTO_INCREMENT PRIMARY KEY,
         idea_id BIGINT NOT NULL,
         user_id VARCHAR(255) NOT NULL,
         text TEXT NOT NULL
     );
     ```

3. **Build the project:**
   ```bash
   mvn clean install
   ```

4. **Run the application:**
   ```bash
   java -jar target/vote-comment-service-0.0.1-SNAPSHOT.jar
   ```

The Vote Comment Service will be accessible at http://localhost:8084.
