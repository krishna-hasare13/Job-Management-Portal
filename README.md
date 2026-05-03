# Job Management Portal

A full-stack college semester project for managing job listings, student profiles, and job applications (similar to a University Training and Placement Cell Portal). Built with a **Spring Boot** backend and designed to integrate with a **React** frontend, featuring role-based user authentication, job postings, profile management, and file uploads.

## 📋 Project Structure

```text
Job Management Portal/
├── demo/                 # Spring Boot backend
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── frontend/            # React + Vite frontend (Pending implementation)
│   ├── src/
│   ├── package.json
│   └── vite.config.js
│
└── README.md           # This file
```

## 🛠️ Prerequisites

Before you start, ensure you have the following installed:

### Backend Requirements
- **Java Development Kit (JDK)**: Version 21 or higher
- **Maven**: Version 3.6 or higher (or use the included `mvnw` wrapper)
- **PostgreSQL**: Database (or use the configured Supabase PostgreSQL pooler instance)

### Frontend Requirements (Future)
- **Node.js**: Version 16 or higher
- **npm**: Version 7 or higher

## 📦 Tech Stack

### Backend
- **Spring Boot**: 4.0.2
- **Java**: 21
- **Spring Security + JWT**: For stateless, role-based authentication
- **Spring Data JPA**: For database operations
- **PostgreSQL (Supabase)**: Database
- **AWS S3 Java SDK**: For handling resume and profile picture uploads
- **Lombok**: For boilerplate code reduction

### Frontend (Planned)
- **React**: 19.2.0
- **Vite**: Build tool
- **Tailwind CSS**: UI styling
- **Axios**: HTTP client
- **React Router**: Navigation

## 🚀 Getting Started

### 1. Clone or Navigate to Project Directory

```bash
cd "Job Management Portal"
```

### 2. Backend Setup

#### Step 1: Navigate to Backend Directory
```bash
cd demo
```

#### Step 2: Configure Database and AWS S3

Edit the configuration in `src/main/resources/application.properties`:

```properties
# Supabase / PostgreSQL Credentials
spring.datasource.url=jdbc:postgresql://your-host:6543/postgres
spring.datasource.username=your-username
spring.datasource.password=your-password
spring.datasource.driver-class-name=org.postgresql.Driver

# AWS S3 Settings (For File Uploads)
cloud.aws.s3.enabled=true
cloud.aws.credentials.access-key=your_access_key
cloud.aws.credentials.secret-key=your_secret_key
cloud.aws.region.static=your_region
cloud.aws.s3.bucket=your_bucket_name
```

#### Step 3: Build the Backend

**Using Maven Wrapper (Windows):**
```bash
mvnw clean compile
```

**Using system Maven (if installed):**
```bash
mvn clean compile
```

#### Step 4: Run the Backend

```bash
mvnw spring-boot:run
```
The backend will start on `http://localhost:8080`.

## 🔌 API Endpoints

The backend provides a comprehensive RESTful API protected by JWT and Role-Based Access Control (RBAC):

### Authentication (`/api/auth`)
- `POST /register` - Register a new user (`STUDENT` or `ADMIN`)
- `POST /login` - Login user and receive a JWT token + User Role/PRN

### Student Profile (`/api/profile`)
- `GET /` - Fetch the currently logged-in student's profile (CGPA, Branch, Skills, etc.)
- `PUT /` - Update the student's profile details

### Jobs (`/api/jobs`)
- `GET /` - Get all open jobs
- `GET /{id}` - Get specific job details
- `POST /` - Create a new job posting **(ADMIN Only)**
- `PUT /{id}` - Update a job posting **(ADMIN Only)**
- `DELETE /{id}` - Delete/Close a job posting **(ADMIN Only)**

### Job Applications (`/api/applications`)
- `POST /job/{jobId}` - Apply for an open job (Includes resume URL)
- `GET /my` - View all jobs applied to by the current student
- `GET /job/{jobId}` - View all applicants for a specific job **(ADMIN Only)**
- `PUT /{id}/status` - Update an application's status (e.g., APPLIED -> SHORTLISTED) **(ADMIN Only)**

### File Uploads (`/api/files`)
- `POST /upload` - Upload a file (e.g., Resume in PDF format) to AWS S3

## 💾 Database Schema

The application consists of the following core entities:

### 1. User Entity
- `id` (UUID, Primary Key)
- `email` (Unique)
- `prn` (Student Roll Number)
- `password` (Encrypted via BCrypt)
- `role` (STUDENT or ADMIN)

### 2. StudentProfile Entity
- `id` (UUID, Primary Key)
- `user_id` (One-to-One Foreign Key)
- `branch`
- `cgpa`
- `graduationYear`
- `skills` (Text)
- `resumeUrl`

### 3. Job Entity
- `id` (Long, Primary Key)
- `companyName`
- `role`
- `description`
- `packageLpa`
- `location`
- `status` (OPEN/CLOSED)
- `skillsRequired`
- `deadline`
- `experienceRequired`
- `createdAt`

### 4. JobApplication Entity
- `id` (UUID, Primary Key)
- `user_id` (Many-to-One Foreign Key)
- `job_id` (Many-to-One Foreign Key)
- `status` (APPLIED, SHORTLISTED, INTERVIEWED, SELECTED, REJECTED)
- `appliedAt`
- `resumeUrl` (Specific to this application)

## 🔐 Security Features

- **JWT Authentication**: Stateless token-based authentication.
- **Spring Security Method Security**: Utilizes `@PreAuthorize("hasRole('ADMIN')")` to strictly protect admin endpoints.
- **Global Exception Handling**: Returns clean `ErrorResponse` DTOs with timestamps and statuses for exceptions like `ResourceNotFoundException` and `BadRequestException`.
- **Password Encryption**: Uses `BCryptPasswordEncoder` for secure storage.

## 👥 Contributing

This is a college semester project. For modifications or improvements:
1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Document your changes

## 📄 License
This project is part of a college semester assignment.

---
**Last Updated**: May 2026
