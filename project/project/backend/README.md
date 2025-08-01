# Electronic Health Record System - Spring Boot Backend

A comprehensive Electronic Health Record (EHR) system backend built with Spring Boot, providing RESTful APIs for managing patients, doctors, appointments, and medical records.

## Features

- **Patient Management**: Complete CRUD operations for patient records
- **Doctor Management**: Manage doctor profiles, specialties, and availability
- **Appointment Scheduling**: Book, update, and manage appointments
- **Medical Records**: Store and manage patient medical history and documents
- **User Authentication**: JWT-based authentication and authorization
- **Role-based Access Control**: Different access levels for admins, doctors, nurses, etc.
- **Search and Filtering**: Advanced search capabilities across all entities
- **API Documentation**: Comprehensive Swagger/OpenAPI documentation
- **Data Validation**: Input validation and error handling
- **Audit Trail**: Track creation and modification timestamps

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Data JPA**
- **Spring Security**
- **PostgreSQL**
- **JWT Authentication**
- **ModelMapper**
- **Swagger/OpenAPI 3**
- **Maven**

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL 12 or higher

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd ehr-system-backend
```

### 2. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE ehr_system;
CREATE USER ehr_user WITH PASSWORD 'ehr_password';
GRANT ALL PRIVILEGES ON DATABASE ehr_system TO ehr_user;
```

### 3. Configuration

Update the database configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ehr_system
spring.datasource.username=ehr_user
spring.datasource.password=ehr_password
```

### 4. Build and Run

```bash
# Build the project
mvn clean compile

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 5. API Documentation

Once the application is running, you can access the Swagger UI at:
`http://localhost:8080/swagger-ui.html`

## API Endpoints

### Patient Management
- `GET /api/patients` - Get all patients (with pagination)
- `GET /api/patients/{id}` - Get patient by ID
- `POST /api/patients` - Create new patient
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient (soft delete)
- `GET /api/patients/search?searchTerm={term}` - Search patients

### Doctor Management
- `GET /api/doctors` - Get all doctors (with pagination)
- `GET /api/doctors/{id}` - Get doctor by ID
- `POST /api/doctors` - Create new doctor
- `PUT /api/doctors/{id}` - Update doctor
- `DELETE /api/doctors/{id}` - Delete doctor (soft delete)
- `GET /api/doctors/specialty/{specialty}` - Get doctors by specialty

### Appointment Management
- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `POST /api/appointments` - Create new appointment
- `PUT /api/appointments/{id}` - Update appointment
- `DELETE /api/appointments/{id}` - Cancel appointment

### Medical Records Management
- `GET /api/medical-records` - Get all medical records
- `GET /api/medical-records/{id}` - Get medical record by ID
- `POST /api/medical-records` - Create new medical record
- `PUT /api/medical-records/{id}` - Update medical record
- `GET /api/medical-records/patient/{patientId}` - Get records by patient

## Database Schema

The application uses the following main entities:

- **Patient**: Patient information and demographics
- **Doctor**: Doctor profiles and specialties
- **Appointment**: Appointment scheduling and management
- **MedicalRecord**: Medical history and documents
- **User**: System users and authentication
- **Role**: User roles and permissions

## Security

The application implements JWT-based authentication with role-based access control:

- **ADMIN**: Full system access
- **DOCTOR**: Access to patients and medical records
- **NURSE**: Limited patient and appointment access
- **RECEPTIONIST**: Appointment and basic patient access

## Environment Profiles

- **Development**: `application-dev.properties`
- **Production**: `application-prod.properties`

Run with specific profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Testing

Run tests:
```bash
mvn test
```

## Building for Production

```bash
mvn clean package
java -jar target/ehr-system-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## Docker Support

Create a `Dockerfile`:

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ehr-system-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

Build and run:
```bash
docker build -t ehr-system .
docker run -p 8080:8080 ehr-system
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support and questions, please contact the development team or create an issue in the repository.