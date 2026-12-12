# Medinexus – Healthcare Management Platform

## About this Project

Medinexus is a healthcare management platform designed to connect patients, doctors, and hospitals through a centralized application.

- **My contribution:** Developed backend functionality using Java and Spring Boot.
- Implemented REST APIs and database operations using Spring Data JPA and MySQL.
- Worked on authentication and authorization using Spring Security and JWT.
- Designed entities, DTOs, repositories, and service-layer business logic.
- Integrated external services including Google Places, Cloudinary, and Gemini.
- **Hardest problem solved:** Implementing secure healthcare workflows with role-based access and doctor verification.
- **What I would improve next:** Expand automated testing, strengthen API documentation, and improve error handling.

## Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Spring Security
- JWT Authentication
- Maven
- Google Places API
- Cloudinary
- Google Gemini API

## Backend Configuration

The backend uses environment variables to manage database credentials and external API secrets.

Create a `.env` file in the backend directory:

```properties
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
GOOGLE_MAPS_API_KEY=your_google_maps_key
JWT_SECRET=your_jwt_secret
CLOUDINARY_CLOUD_NAME=your_cloudinary_cloud_name
CLOUDINARY_API_KEY=your_cloudinary_api_key
CLOUDINARY_API_SECRET=your_cloudinary_api_secret
GEMINI_API_KEY=your_gemini_api_key
```

Never commit real credentials or API keys to GitHub.

## Running the Backend

Prerequisites:
- Java 21
- Maven
- MySQL

1. Create a MySQL database named `medinexus`.
2. Configure the required environment variables in `.env`.
3. Navigate to the backend directory.
4. Run:

```bash
mvn clean install
mvn spring-boot:run
```

The backend runs at:

`http://localhost:8081`

## Testing

Run the backend tests using:

```bash
mvn test
```

## AI Tools Used

To be completed with an accurate disclosure of the AI tools used during development and documentation.
