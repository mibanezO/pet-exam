# Pet Exam Application

`pet-exam` is a Spring Boot application built with Java 17 and Gradle. It provides REST API endpoints to retrieve and create pet records by interacting asynchronously with the external [Swagger PetStore API](https://petstore.swagger.io/v2/) via Retrofit.

---

## Table of Contents

- [Prerequisites](#prerequisites)
- [How to Run the Project Using Gradle](#how-to-run-the-project-using-gradle)
  - [Run the Application](#run-the-application)
  - [Run the Tests](#run-the-tests)
  - [Build the Project](#build-the-project)
- [API Endpoints & Postman Examples](#api-endpoints--postman-examples)
  - [1. Get Pet by ID](#1-get-pet-by-id)
  - [2. Create Pet (Post Pet)](#2-create-pet-post-pet)
- [Postman Collection](#postman-collection)

---

## Prerequisites

- **Java**: JDK 17 or higher
- **Gradle**: Gradle wrapper included (`./gradlew`)

---

## How to Run the Project Using Gradle

### Run the Application

To start the Spring Boot application using the Gradle wrapper, run:

```bash
./gradlew bootRun
```

On Windows Command Prompt:

```cmd
gradlew.bat bootRun
```

The application will start on port `8080` with context path `/api` (base URL: `http://localhost:8080/api`).

### Run the Tests

To execute all unit and integration tests:

```bash
./gradlew test
```

### Build the Project

To build the executable JAR file:

```bash
./gradlew build
```

The generated JAR will be located under `build/libs/pet-exam-0.0.1-SNAPSHOT.jar`.

---

## API Endpoints & Postman Examples

The API endpoints are served under the base URL: `http://localhost:8080/api`.

### 1. Get Pet by ID

Retrieves pet details by ID from the PetStore API.

- **HTTP Method**: `GET`
- **URL**: `http://localhost:8080/api/pet/{petId}`

#### Example Request

- **URL**: `http://localhost:8080/api/pet/10000023`

#### cURL Example

```bash
curl -X GET http://localhost:8080/api/pet/10000023
```

#### Example Response (`200 OK`)

```json
{
  "id": 10000023,
  "name": "testPet123",
  "status": "available"
}
```

---

### 2. Create Pet (Post Pet)

Creates a new pet record via the PetStore API.

- **HTTP Method**: `POST`
- **URL**: `http://localhost:8080/api/pet`
- **Headers**: `Content-Type: application/json`

#### Example Request Body

```json
{
  "id": 10000023,
  "name": "testPet123",
  "status": "available"
}
```

#### cURL Example

```bash
curl -X POST http://localhost:8080/api/pet \
  -H "Content-Type: application/json" \
  -d '{
    "id": 10000023,
    "name": "testPet123",
    "status": "available"
  }'
```

#### Example Response (`200 OK`)

```json
{
  "name": "testPet123",
  "status": "available",
  "transactionId": "550e8400-e29b-41d4-a716-446655440000",
  "dateCreated": "2026-07-31T17:00:00"
}
```

---

## Postman Collection

A pre-configured Postman collection is included in the project under the `postman` directory:

- File: [`postman/Pet Test.postman_collection.json`](file://./postman/Pet%20Test.postman_collection.json)

### How to Import and Use in Postman

1. Open **Postman**.
2. Click **Import** in the top-left corner.
3. Choose the file `postman/Pet Test.postman_collection.json`.
4. Ensure your local application is running via `./gradlew bootRun`.
5. Run requests inside the **Pet Test** collection (`Get Pet`, `Post Pet`).
