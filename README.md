# Medinexus – Healthcare Management Platform

Medinexus is a healthcare management platform designed to connect patients, doctors, pharmacies, and hospitals through a centralized application. It combines a React frontend with a Java Spring Boot backend to support healthcare workflows, authentication, doctor verification, and related services.

## About This Project

- **What it does:** Provides a centralized healthcare platform with separate interfaces for patients, doctors, pharmacies, hospitals, and administrators.
- **My contribution:** Worked on frontend and backend development, including React-based interfaces and REST API development using Java and Spring Boot.
- Designed backend components using controllers, services, DTOs, entities, and repositories.
- Implemented database operations using Spring Data JPA and MySQL.
- Worked on authentication and authorization using Spring Security and JWT.
- Implemented request validation and centralized exception handling.
- Integrated external services including Google Places, Cloudinary, and Google Gemini.
- **Hardest problem solved:** Implementing secure healthcare workflows with role-based access and doctor verification.
- **What I would improve next:** Expand automated test coverage, improve API documentation, and strengthen production-oriented error handling and configuration.

## Technology Stack

### Frontend
- React 19
- Vite
- JavaScript
- React Router
- Axios
- Tailwind CSS

### Backend
- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Spring Security
- JWT
- Maven

### Database
- MySQL

### External Integrations
- Google Places API
- Cloudinary
- Google Gemini API

### Testing
- JUnit 5
- Mockito
- Spring Boot Test

## Project Structure

```text
medinexus/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
│
├── medinexus-frontend-complete/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
└── README.md
```

## Backend Architecture

The backend follows a layered architecture:

```text
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
MySQL Database
```

- **Controller Layer:** Handles incoming HTTP requests and returns responses.
- **Service Layer:** Contains business logic and validation.
- **Repository Layer:** Handles database operations through Spring Data JPA.
- **Entity Layer:** Represents database entities.
- **DTO Layer:** Defines request and response data structures.

## Key Backend Features

- REST API development.
- JWT-based authentication.
- Role-based authorization using Spring Security.
- Request validation using Jakarta Bean Validation.
- Centralized exception handling.
- Doctor verification checks.
- Doctor availability management.
- Database persistence using Spring Data JPA.
- External API integrations.

## Example API – Add Doctor Availability

This endpoint allows an authenticated and verified doctor to add an availability slot.

**Endpoint**

```http
POST /api/doctors/availability
```

**Authentication**

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

**Request Body**

```json
{
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "17:00:00"
}
```

**Illustrative Successful Response**

```json
{
  "id": 10,
  "doctorId": 1,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "17:00:00",
  "active": true
}
```

**Validation and Business Rules**

- Day of the week, start time, and end time are required.
- Start time must be earlier than end time.
- Only verified doctors can add availability.
- The endpoint requires the DOCTOR role.

**Example Invalid Input**

```json
{
  "dayOfWeek": "MONDAY",
  "startTime": "18:00:00",
  "endTime": "09:00:00"
}
```

The service rejects this request because the start time is not earlier than the end time.

## Getting Started

### Prerequisites

- Java 21
- Maven
- MySQL
- Node.js and npm
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/vaish12345678/medinexus.git
cd medinexus
```

### 2. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE medinexus;
```

### 3. Configure the Backend

Navigate to the backend directory:

```bash
cd backend
```

Create a `.env` file inside the backend directory:

```properties
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password

GOOGLE_MAPS_API_KEY=your_google_maps_api_key

JWT_SECRET=your_jwt_secret

CLOUDINARY_CLOUD_NAME=your_cloudinary_cloud_name
CLOUDINARY_API_KEY=your_cloudinary_api_key
CLOUDINARY_API_SECRET=your_cloudinary_api_secret

GEMINI_API_KEY=your_gemini_api_key
```

Replace the placeholders with your own configuration values.

**Security:** Never commit real credentials, passwords, JWT secrets, or API keys to GitHub.

### 4. Run the Backend

From the `backend` directory:

```bash
mvn clean install
```

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8081
```

### 5. Configure and Run the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd medinexus-frontend-complete
```

Install dependencies:

```bash
npm install
```

The frontend includes an `.env.example` file. For local development, create a `.env` file with:

```env
VITE_API_URL=http://localhost:8081/api
```

Start the frontend:

```bash
npm run dev
```

Open the application at:

```text
http://localhost:5173
```

To create a production frontend build:

```bash
npm run build
```

## Testing

The backend uses JUnit 5 and Mockito for automated testing.

Run the complete backend test suite from the `backend` directory:

```bash
mvn clean test
```

**Current verified test results:**

- Total tests: 5
- Failures: 0
- Errors: 0
- Build status: SUCCESS

Doctor availability service tests cover:

1. Successfully adding availability for a verified doctor.
2. Rejecting an unverified doctor.
3. Rejecting an invalid time range.
4. Preventing a doctor from deleting another doctor's availability.

The application context loading test also verifies that the Spring Boot application starts successfully in the test environment.

## AI Tools Used

- **ChatGPT (OpenAI):** Used for development assistance, backend code review, debugging support, test-case drafting, and README preparation.
- **Google Gemini:** Used for frontend development assistance and suggestions.

AI tools were used as development aids. Project implementation and integration were carried out as part of the development work.

## Future Improvements

- Expand automated testing across backend API workflows.
- Add comprehensive API documentation.
- Improve exception handling with more specific application exceptions.
- Strengthen production database configuration and deployment practices.

## Repository

**GitHub:** https://github.com/vaish12345678/medinexus

---

This project is a work in progress, and further improvements are planned as development continues.
