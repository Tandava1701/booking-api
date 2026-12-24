# Appointment Booking API
 
A REST API for booking 30-minute appointment slots, for example at a clinic or salon.
 ![Swagger UI](swagger.png)
## Features
- Create, view, update and cancel appointments
- Double-booking protection (one booking per slot)
- Input validation
- Login with HTTP Basic authentication
- Interactive API docs with Swagger UI
- Runs with Docker Compose
 
## Tech stack
Java 21, Spring Boot, Spring Data JPA, Spring Security, MySQL, Docker
 
## Run with Docker
Start Docker Desktop, then set two passwords and start the app.
 
Windows Command Prompt:
 
    set "DB_PASSWORD=choose_a_password"
    set "ADMIN_PASSWORD=choose_a_password"
    docker compose up --build
 
Git Bash, Linux or macOS:
 
    export DB_PASSWORD=choose_a_password
    export ADMIN_PASSWORD=choose_a_password
    docker compose up --build
 
Open http://localhost:8080/swagger-ui/index.html, click **Authorize** and log in as `admin` with your admin password.
 

 **Live demo:** https://booking-api-production-cb58ca45.up.railway.app/swagger-ui/index.html
(Login available on request)
## Endpoints
| Method | Path | Purpose |
|---|---|---|
| GET | /appointments | List appointments |
| POST | /appointments | Book a slot |
| PUT | /appointments/{id} | Change a booking |
| DELETE | /appointments/{id} | Cancel a booking |
 
## Example request
```json
{
  "customerName": "Ravi",
  "phoneNumber": "9876543210",
  "startTime": "2030-01-05T10:00:00"
}
```
 
## Response codes
- 200 / 201 / 204: success
- 400: invalid input, past time, or time not on :00 or :30
- 401: not logged in
- 404: booking not found
- 409: slot already booked
 
## Limitations and next steps
- Single admin user; no roles yet
- CSRF protection is disabled for API testing
- Needs HTTPS before real use
 