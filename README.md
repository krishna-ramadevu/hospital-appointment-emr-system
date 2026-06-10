# Hospital Appointment & EMR Management System

A production-ready, interview-friendly REST API backend built with **Java 21**, **Spring Boot 3.2.5**, and **MySQL 8+**.

---

## Project Description

This system provides a complete backend for managing hospital appointments and Electronic Medical Records (EMR). It supports three user roles — **Patient**, **Doctor**, and **Admin** — with Role-Based Access Control (RBAC) enforced via Spring Security.

---

## Features

- ✅ 18+ REST APIs for appointment scheduling and EMR workflows
- ✅ Role-Based Access Control (RBAC) — PATIENT, DOCTOR, ADMIN
- ✅ BCrypt password encoding for secure authentication
- ✅ Appointment conflict validation (no double-booking per doctor)
- ✅ Automatic daily token number generation per doctor
- ✅ Global exception handling with meaningful error messages
- ✅ Request validation using Jakarta Validation API
- ✅ DTO pattern — entities never exposed directly from controllers
- ✅ Layered architecture: Controller → Service → Repository

---

## Tech Stack

| Technology          | Version  |
|---------------------|----------|
| Java                | 21       |
| Spring Boot         | 3.2.5    |
| Spring Security     | 6.x      |
| Spring Data JPA     | 3.x      |
| MySQL               | 8+       |
| Lombok              | Latest   |
| Maven               | 3.x      |

---

## Database Tables

### users
| Column      | Type         | Notes              |
|-------------|--------------|---------------------|
| id          | BIGINT PK    | Auto-increment      |
| full_name   | VARCHAR      | Required            |
| email       | VARCHAR      | Unique, required    |
| password    | VARCHAR      | BCrypt-encoded      |
| role        | ENUM         | PATIENT/DOCTOR/ADMIN|
| phone_number| VARCHAR      | Optional            |

### patients
| Column        | Type      | Notes           |
|---------------|-----------|-----------------|
| id            | BIGINT PK | Auto-increment  |
| user_id       | FK → users| OneToOne        |
| date_of_birth | DATE      |                 |
| address       | VARCHAR   |                 |

### doctors
| Column           | Type      | Notes           |
|------------------|-----------|-----------------|
| id               | BIGINT PK | Auto-increment  |
| user_id          | FK → users| OneToOne        |
| specialization   | ENUM      |                 |
| experience       | INT       | Years           |
| consultation_fee | DOUBLE    |                 |

### appointments
| Column       | Type           | Notes                |
|--------------|----------------|----------------------|
| id           | BIGINT PK      | Auto-increment       |
| token_number | INT            | Auto-generated daily |
| patient_id   | FK → patients  |                      |
| doctor_id    | FK → doctors   |                      |
| date         | DATE           |                      |
| time         | TIME           |                      |
| status       | ENUM           | SCHEDULED/COMPLETED/CANCELLED |
| reason       | VARCHAR        | Optional             |

### medical_records
| Column         | Type              | Notes         |
|----------------|-------------------|---------------|
| id             | BIGINT PK         | Auto-increment|
| patient_id     | FK → patients     |               |
| doctor_id      | FK → doctors      |               |
| appointment_id | FK → appointments | Unique        |
| diagnosis      | VARCHAR(1000)     |               |
| prescription   | VARCHAR(1000)     |               |
| date           | DATE              | Auto-set today|

---

## Setup Instructions

### Prerequisites
- Java 21
- Maven 3.x
- MySQL 8+
- IntelliJ IDEA (recommended)

### 1. Clone / Extract the Project
Extract the zip file and open the `hospital-emr` folder in IntelliJ IDEA.

### 2. Configure MySQL
Create a MySQL database (or let Spring auto-create it):
```sql
CREATE DATABASE hospital_emr;
```

Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_emr?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application starts on: **http://localhost:8080**

---

## API Endpoints

### AUTH (Public)
| Method | Endpoint         | Description           |
|--------|------------------|-----------------------|
| POST   | /auth/register   | Register a new user   |
| POST   | /auth/login      | Login with credentials|

### PATIENT (ADMIN / PATIENT)
| Method | Endpoint          | Role         | Description           |
|--------|-------------------|--------------|-----------------------|
| GET    | /patients         | ADMIN        | Get all patients      |
| GET    | /patients/{id}    | ADMIN/PATIENT| Get patient by ID     |
| PUT    | /patients/{id}    | ADMIN/PATIENT| Update patient profile|

### DOCTOR (All authenticated)
| Method | Endpoint                             | Role         | Description                    |
|--------|--------------------------------------|--------------|--------------------------------|
| GET    | /doctors                             | All          | Get all doctors                |
| GET    | /doctors/{id}                        | All          | Get doctor by ID               |
| GET    | /doctors/specialization/{spec}       | All          | Filter doctors by specialization|
| PUT    | /doctors/{id}                        | ADMIN/DOCTOR | Update doctor profile          |

### APPOINTMENT
| Method | Endpoint                        | Role           | Description              |
|--------|---------------------------------|----------------|--------------------------|
| POST   | /appointments                   | PATIENT/ADMIN  | Book appointment         |
| GET    | /appointments/{id}              | All            | Get appointment by ID    |
| GET    | /appointments/patient/{id}      | PATIENT/ADMIN  | Get patient appointments |
| GET    | /appointments/doctor/{id}       | DOCTOR/ADMIN   | Get doctor appointments  |
| PUT    | /appointments/{id}/status       | DOCTOR/ADMIN   | Update status            |
| DELETE | /appointments/{id}              | PATIENT/ADMIN  | Delete appointment       |

### MEDICAL RECORD
| Method | Endpoint                         | Role                   | Description           |
|--------|----------------------------------|------------------------|-----------------------|
| POST   | /medical-records                 | DOCTOR                 | Create EMR            |
| GET    | /medical-records/{id}            | DOCTOR/ADMIN/PATIENT   | Get record by ID      |
| GET    | /medical-records/patient/{id}    | DOCTOR/ADMIN/PATIENT   | Get patient's records |

---

## Security Overview

- **Authentication**: HTTP Basic Auth (email + password)
- **Password Storage**: BCrypt hashing via `BCryptPasswordEncoder`
- **Authorization**: Method-level RBAC using `@PreAuthorize`
- **Roles**: `ROLE_PATIENT`, `ROLE_DOCTOR`, `ROLE_ADMIN`
- **Public Endpoints**: `/auth/register`, `/auth/login`
- **No JWT**: Simple session-less HTTP Basic for interview clarity

### Sample Credentials Format (HTTP Basic)
```
Authorization: Basic base64(email:password)
```

---

## Sample API Requests

### Register a Patient
```json
POST /auth/register
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "PATIENT",
  "phoneNumber": "9876543210"
}
```

### Book an Appointment
```json
POST /appointments
{
  "patientId": 1,
  "doctorId": 1,
  "date": "2024-12-20",
  "time": "10:00:00",
  "reason": "Chest pain"
}
```

### Create a Medical Record
```json
POST /medical-records
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentId": 1,
  "diagnosis": "Mild hypertension",
  "prescription": "Amlodipine 5mg once daily"
}
```

---

## Project Structure

```
hospital-emr/
├── src/main/java/com/hospital/emr/
│   ├── HospitalEmrApplication.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── PatientController.java
│   │   ├── DoctorController.java
│   │   ├── AppointmentController.java
│   │   └── MedicalRecordController.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── PatientService.java
│   │   ├── DoctorService.java
│   │   ├── AppointmentService.java
│   │   ├── MedicalRecordService.java
│   │   └── impl/
│   │       ├── AuthServiceImpl.java
│   │       ├── PatientServiceImpl.java
│   │       ├── DoctorServiceImpl.java
│   │       ├── AppointmentServiceImpl.java
│   │       └── MedicalRecordServiceImpl.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── PatientRepository.java
│   │   ├── DoctorRepository.java
│   │   ├── AppointmentRepository.java
│   │   └── MedicalRecordRepository.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Patient.java
│   │   ├── Doctor.java
│   │   ├── Appointment.java
│   │   └── MedicalRecord.java
│   ├── dto/
│   │   ├── request/
│   │   │   ├── RegisterRequest.java
│   │   │   ├── LoginRequest.java
│   │   │   ├── PatientRequest.java
│   │   │   ├── DoctorRequest.java
│   │   │   ├── AppointmentRequest.java
│   │   │   └── MedicalRecordRequest.java
│   │   └── response/
│   │       ├── ApiResponse.java
│   │       ├── AuthResponse.java
│   │       ├── PatientResponse.java
│   │       ├── DoctorResponse.java
│   │       ├── AppointmentResponse.java
│   │       └── MedicalRecordResponse.java
│   ├── enums/
│   │   ├── Role.java
│   │   ├── AppointmentStatus.java
│   │   └── Specialization.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java
│   ├── security/
│   │   └── CustomUserDetailsService.java
│   └── config/
│       ├── AppConfig.java
│       └── SecurityConfig.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

---

## Resume Bullet Points

- Developed and integrated **18+ REST APIs** supporting appointment scheduling and EMR workflows using Spring Boot 3.2.5
- Implemented **Role-Based Access Control (RBAC)** using Spring Security 6 for Patient, Doctor, and Admin roles with `@PreAuthorize`
- Designed **5 relational MySQL tables** with foreign key constraints and JPA entity relationships (OneToOne, OneToMany)
- Applied **DTO pattern** and layered architecture (Controller → Service → Repository) to decouple business logic from persistence
- Integrated **global exception handling** and Jakarta Bean Validation for robust input validation
- Implemented **appointment conflict detection** and **doctor-wise daily token generation** using custom JPQL queries
