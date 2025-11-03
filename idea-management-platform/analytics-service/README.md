# Analytics Service

This is the Analytics Service for the Idea Management Platform. It reads trending ideas and leaderboard from Redis and exposes APIs for analytics.

## How to Run

1. **Prerequisites:**
   - Java 17
   - Maven
   - Redis
   - Eureka Server running
   - Vote Comment Service running

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   java -jar target/analytics-service-0.0.1-SNAPSHOT.jar
   ```

The Analytics Service will be accessible at http://localhost:8085.
