# Clinic Medical Records Service

A simple Spring Boot service for managing clinic visit records (medical records) of patients.

## Tech Stack
- Java 17+
- Spring Boot
- Spring Web (REST API)
- Spring Data JPA
- H2 (in-memory database)
- Bean Validation
- OpenAPI / Swagger UI
- JUnit 5 + Mockito (service layer tests)


## Features
- Create, read, update and delete patient visit records
- Business rule: **cannot create/update a record for a non-existing patient**
- List all records by `patientId`
- Optional filtering by doctor name or visit date range (if implemented in your controller/service)


## Project Structure (high level)
- `api` - controllers, DTOs, exception handler
- `domain` - service layer, business exceptions, (optional) events
- `infrastructure` - persistence entities and repositories


## How to Run

### Requirements
- Java 17+
- Maven 3.8+

### Start the application
```bash
mvn clean test
mvn spring-boot:run
```

The app starts on:
```
http://localhost:8080
```

## Database (H2)

This project uses an in-memory H2 database.

### H2 Console
- `http://localhost:8080/h2-console`

**Connection settings:**
- **JDBC URL:** `jdbc:h2:mem:clinicdb`
- **Username:** `sa`
- **Password:** *(empty)*

### Test data
A demo patient is inserted on startup (so you can create records immediately):
- `patientId = 1`

This is configured in:
- `src/main/resources/data.sql`

> If you use `data.sql`, make sure the following is set in `application.yml`:
> `spring.jpa.defer-datasource-initialization=true`


## API Documentation (Swagger / OpenAPI)

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`


## REST API Endpoints

### Create a record
- `POST /records`

**Request body example:**
```json
{
  "patientId": 1,
  "visitDate": "2026-01-10T12:00:00",
  "diagnosis": "diabet",
  "treatment": "no sugar",
  "doctorName": "Dr. House"
}
```

**Get a record by id**

- `GET /records/{id}`

**Get all records for a patient**

- `GET /records/patient/{patientId}`

### Optional query params (if implemented):

- `doctor` - filter by doctor name

- `from and to `- filter by visit date range (ISO date-time)

**Examples:**

- `GET /records/patient/1?doctor=Dr.%20House`

- `GET /records/patient/1?from=2026-01-01T00:00:00&to=2026-12-31T23:59:59`

**Update a record**

- `PUT /records/{id}`

**Request body example:**
```json
{
  "patientId": 1,
  "visitDate": "2026-01-11T10:00:00",
  "diagnosis": "diabet2",
  "treatment": "healthy food",
  "doctorName": "Dr.Aknur"
}
```
**Delete a record**

- `DELETE /records/{id}`

### Postman Collection

- `postman/Clinic.postman_collection.json`

**Import steps:**
Postman → Import → select the JSON file.

**Base URL:**

- `http://localhost:8080`


Postman collection link: 

https://web.postman.co/workspace/My-Workspace~c78040eb-d3a8-4c6f-8691-4173a9918206/collection/41303091-c1df6280-dfbd-44a2-adbf-46b05f80a6cf?action=share&source=copy-link&creator=41303091

### Testing

**Run unit tests (service layer):**
```
mvn test
```
