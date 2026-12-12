# Medinexus – Healthcare Management Platform

Medinexus is a centralized healthcare management platform designed to connect patients, doctors, hospitals, pharmacies and administrators through one application. It combines a React frontend with a Java Spring Boot backend and MySQL database to support healthcare-related workflows, patient and doctor management, consultations, prescriptions, nearby healthcare services and more.

## About This Project

- **What it does:** Provides a unified healthcare platform with separate interfaces and workflows for patients, doctors, pharmacies, hospitals and administrators.
- **My contribution:** Contributed to frontend and backend development, including React interfaces and REST API development using Java and Spring Boot.
- **Backend work:** Worked with controllers, services, DTOs, entities and repositories; implemented database persistence, authentication, authorization, request validation and exception handling.
- **Platform modules:** Worked on healthcare workflows involving doctor verification and availability, consultations, prescriptions, pharmacy and medicine-related services, and nearby healthcare facilities.
- **Integrations:** Worked with Google Places, Cloudinary and Google Gemini integrations.
- **Hardest problem:** Implementing secure healthcare workflows with role-based access and doctor verification while keeping the backend organized into separate layers.
- **What I would improve next:** Expand automated tests across all modules, improve API documentation, strengthen error handling and complete production-ready deployment configuration.

## Platform Modules and Features

### 1. Patient Management
- Patient-facing interface and healthcare workflows.
- Patient account and profile-related functionality.
- Access to healthcare services available through the platform.

### 2. Doctor Management
- Doctor-facing interface and profile management.
- Doctor verification workflows.
- Doctor availability management.
- Role-based access to doctor-specific functionality.

### 3. Appointments and Consultations
- Healthcare appointment and consultation-related workflows.
- Patient and doctor interactions through the platform.
- Consultation-related management features.

### 4. Digital Prescriptions
- Prescription-related healthcare workflows.
- Digital prescription management functionality.

### 5. Nearby Healthcare Services and Google Maps
- Google Places integration for location-based healthcare discovery.
- Nearby healthcare facilities and service discovery.
- Nearby hospitals, pharmacies and blood banks.
- Nearby ambulance service discovery through the available backend endpoint.

**Note:** Nearby ambulance discovery should not be confused with a complete ambulance booking workflow.

### 6. Pharmacy and Medicine Management
- Pharmacy-facing interface.
- Medicine-related browsing and management workflows.
- Medicine ordering-related functionality.

### 7. Blood and Organ Donation
- Blood donation and blood request-related workflows.
- Nearby blood bank discovery.
- Organ donation request-related functionality.

### 8. Hospital Management
- Hospital-facing interface and hospital profile-related functionality.
- Hospital-related management workflows.
- Department, doctor and bed management screens.

### 9. AI-Assisted Healthcare
- Google Gemini integration for AI-assisted healthcare functionality, including the symptom-checker feature.

### 10. Authentication and Administration
- JWT-based authentication.
- Role-based authorization using Spring Security.
- Separate interfaces for different user roles.
- Administrative management functionality.

> **Implementation note:** Medinexus is a work in progress. The availability of a frontend screen does not necessarily mean every related backend workflow is complete. Some features and integrations may require further backend implementation and testing.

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
- Jakarta Bean Validation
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

The backend follows a layered architecture to separate request handling, business logic and database operations.

```text
Client / Frontend
       |
       v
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

- **Controller Layer:** Handles HTTP requests and returns API responses.
- **Service Layer:** Contains business logic and application rules.
- **Repository Layer:** Handles database operations through Spring Data JPA.
- **Entity Layer:** Represents database entities and relationships.
- **DTO Layer:** Defines request and response structures.

## Key Backend Capabilities

- REST API development using Spring Boot.
- JWT-based authentication.
- Role-based authorization using Spring Security.
- Request validation using Jakarta Bean Validation.
- Centralized exception handling.
- Doctor verification checks.
- Doctor availability management.
- MySQL persistence using Spring Data JPA and Hibernate.
- Integration with external services.

## Example API – Add Doctor Availability

This endpoint allows an authenticated and verified doctor to add an availability slot.

### Endpoint

```http
POST /api/doctors/availability
```

### Authentication

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Request Body

```json
{
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "17:00:00"
}
```

### Illustrative Successful Response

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

### Validation and Business Rules

- Day of the week, start time and end time are required.
- Start time must be earlier than end time.
- Only verified doctors can add availability.
- The endpoint requires the `DOCTOR` role.
- A doctor cannot delete another doctor's availability record.

### Example Invalid Input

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

Create a `.env` file inside the `backend` directory:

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

**Security:** Never commit real credentials, passwords, JWT secrets or API keys to GitHub.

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

Create a `.env` file if required:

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

Run the backend test suite from the `backend` directory:

```bash
mvn clean test
```

### Current Verified Test Results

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

- **ChatGPT (OpenAI):** Used for development assistance, debugging support, backend code review, test-case drafting and README preparation.
- **Google Gemini:** Used for frontend development assistance and suggestions, as well as the project's Gemini-based integration.

AI tools were used as development aids. The project implementation, code integration and testing were carried out as part of the development work.

## Future Improvements

- Expand automated test coverage across all backend modules.
- Add comprehensive API documentation.
- Improve exception handling with more specific application exceptions.
- Complete and test remaining frontend-to-backend workflows.
- Strengthen production database configuration, security and deployment practices.

## Repository

**GitHub:** https://github.com/vaish12345678/medinexus

---
