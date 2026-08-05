# Story 1: Setup "Production"
This POC of a production environment demonstrates using karate to test Kafka.
First, the POC demonstrates using karate to test against a "production" Kafka that is running in a Docker container.

# Architecture
Use the dependencies and versions specified in build.gradle.
In general, here are the dependencies and versions used:
- Gradle 9.2 wrapper
- SpringBoot 4.x
- SpringActuator
- SpringCloud 2025
- SpringCloud Stream
- Karate Labs 1.5.2
- Java 25 toolchain
- Docker
- Kafka

# Design
This is the flow: SpringBoot Controller -> Spring Service -> SpringCloud Stream -> Kafka
- Karate tests are launched using the TestRunner pattern. These tests are located in the `src/test/java` directory associated 
with where the tests for the controller will be.  For example: com.myco.customertracking.controllers.CustomerTracker.CustomerTrackerController
will have the following test runner: `src/test/java/com/myco/customertracking/controllers/customertracker/CustomerTrackerTestRunner.java`.
- The TestRunner uses SpringBoot's `@SpringBootTest` annotation to launch the SpringBoot application and then uses 
Karate's `karate.run()` method to run the tests.
- `POST /customers/{id}` returning a success message that the customer was created. No Feign, no mock server. A Kafka topic is written to
describing the customer id that was produced.
- Supporting Java classes needed by Karate will be located in the `src/test/java/com/myco/customertracking/karate` directory.
- Karate should verify Kafka output by calling a Java helper class from `src/test/java/com/myco/customertracking/karate`. 
The helper should consume from the `customer-created` topic and return the received message to the Karate feature.
- The Service uses Spring's `@Service` annotation and uses StreamBridge to write to Kafka.
- Kafka binding configuration is defined in `application.yml`
- Implementation should add:
  - Gradle dependencies and plugins as needed.
  - Spring Boot application class.
  - Customer controller.
  - Customer service.
  - Spring Cloud Stream producer configuration.
  - Karate feature file.
  - Karate JUnit runner.
  - Java Kafka consumer helper used by Karate.

# Implementation Notes
- Use package root `com.myco.customertracking`.
- Use topic name `customer-created`.
- Use Spring Cloud Stream binding name `customerCreated-out-0`.
- Use `StreamBridge.send("customerCreated-out-0", event)`.
- Do not use Feign.
- Do not use a mock server.
- Do not mock Kafka.

## Kafka
- Kafka should be expected to be running externally in Docker before tests are executed.
- Create a Docker Compose file to run Kafka.
- The Kafka event payload is JSON: json { "customerId": "123", "name": "Alice" }

# Acceptance Criteria
- `POST /customers/{id}` returns HTTP `201 Created`.
- The endpoint accepts this JSON body:
```json 
{
"name": "Alice"
}
```
- The endpoint accepts and responds with json.
- The response body contains:
    - `id`
    - `message`
```json
{
  "id": "123",
  "message": "Customer 123 created"
}
```
- The service publishes a Kafka message to topic `customer-created`.
- The Kafka message contains the customer ID from the path.
- The Karate test starts the Spring Boot application using `@SpringBootTest`.
- The Karate test calls `POST /customers/123`.
- The test verifies the HTTP response.
- The test verifies that a Kafka message for customer ID `123` was produced.