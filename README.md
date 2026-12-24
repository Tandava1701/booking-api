# Appointment Booking API
Spring Boot REST API for booking 30-minute slots (one booking per slot).

## Run
Needs Java 21, Maven and a running MySQL.

    export DB_PASSWORD=yourpassword      # Git Bash
    mvn spring-boot:run

## Endpoints
GET /appointments, POST /appointments, PUT /appointments/{id}, DELETE /appointments/{id}

## Try it
    curl -X POST http://localhost:8080/appointments -H "Content-Type: application/json" -d '{"customerName":"Asha","phoneNumber":"+1-555-0100","startTime":"2030-01-01T10:00:00"}'

Run tests with: mvn test
