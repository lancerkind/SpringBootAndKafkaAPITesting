### Spring Boot and Kafka API Testing POC

This project is a Proof of Concept (POC) demonstrating how to build a Spring Boot application that integrates with Kafka 
and uses Karate for end-to-end API and message verification.

### Architecture

The system follows a reactive message-driven architecture:
1.  **REST API**: A Spring Boot `@RestController` exposes an endpoint to create customers.
2.  **Service Layer**: A Spring `@Service` processes the request and prepares the Kafka event.
3.  **Spring Cloud Stream**: Uses `StreamBridge` to decouple the application logic from the Kafka broker.
4.  **Kafka**: A Kafka broker running in KRaft mode (via Docker) acts as the message backbone.
5.  **Karate Tests**: Integration tests that start the application, call the API, and verify both the HTTP response and the message produced in Kafka.

**Flow:**
`Karate Test` -> `REST API (POST)` -> `CustomerService` -> `Spring Cloud Stream` -> `Kafka (customer-created topic)` -> `Karate (via Java Helper)`

### Message Passing via API

#### Create Customer
-   **Endpoint**: `POST /customers/{id}`
-   **Request Body**:
    ```json
    {
      "name": "Alice"
    }
    ```
-   **Response (201 Created)**:
    ```json
    {
      "id": "123",
      "message": "Customer 123 created"
    }
    ```

#### Kafka Message
When a customer is created, a message is published to the `customer-created` topic with the following payload:
```json
{
  "customerId": "123",
  "name": "Alice"
}
```

### Getting Started

#### Prerequisites
-   Docker and Docker Compose
-   Java 25
-   Gradle 9.2+

#### 1. Start the Kafka Server
The POC uses Kafka in KRaft mode, which does not require Zookeeper.
```bash
docker compose up -d
```
Verify the container is running:
```bash
docker compose ps
```

#### 2. Run the Tests
The tests are executed using the Karate TestRunner, which launches the Spring Boot application on a random port.
```bash
./gradlew test
```
The test report will be generated at `build/karate-reports/karate-summary.html` (or similar, depending on the Karate configuration).

#### 3. Stop the Kafka Server
```bash
docker compose down
```

### Project Structure
-   `src/main/java`: Spring Boot application, controller, and service logic.
-   `src/main/resources/application.yml`: Kafka binding configurations.
-   `src/test/java`: Karate feature files, JUnit TestRunner, and Kafka Java helper.
-   `docker-compose.yml`: Kafka KRaft environment definition.
