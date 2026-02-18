# Job Management Portal

A full-stack college semester project for managing job listings and applications. Built with Spring Boot backend and React frontend, featuring user authentication, job postings, and job management capabilities.

## 📋 Project Structure

```
Job Management Portal/
├── demo/                 # Spring Boot backend
│   ├── src/
│   ├── pom.xml
│   └── mvnw
│
├── frontend/            # React + Vite frontend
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
- **PostgreSQL**: Database (or use the configured Supabase instance)

### Frontend Requirements
- **Node.js**: Version 16 or higher
- **npm**: Version 7 or higher (comes with Node.js)

## 📦 Tech Stack

### Backend
- **Spring Boot**: 4.0.2
- **Java**: 21
- **Spring Security**: For authentication
- **Spring Data JPA**: For database operations
- **PostgreSQL**: Database

### Frontend
- **React**: 19.2.0
- **Vite**: Build tool
- **Tailwind CSS**: UI styling
- **Axios**: HTTP client
- **React Router**: Navigation
- **Supabase**: Authentication and database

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

#### Step 2: Configure Database

Edit the database configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://your-host:6543/postgres
spring.datasource.username=your-username
spring.datasource.password=your-password
spring.datasource.driver-class-name=org.postgresql.Driver
```

The project is pre-configured for **Supabase PostgreSQL**. Update the credentials with your Supabase connection details if needed.

#### Step 3: Build the Backend

**Using Maven Wrapper (Windows):**
```bash
mvnw clean install
```

**Using Maven Wrapper (Linux/Mac):**
```bash
./mvnw clean install
```

**Using system Maven (if installed):**
```bash
mvn clean install
```

#### Step 4: Run the Backend

**Using Maven Wrapper:**
```bash
mvnw spring-boot:run
```

**Using system Maven:**
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

#### Step 1: Navigate to Frontend Directory

From the project root:
```bash
cd frontend
```

#### Step 2: Install Dependencies

```bash
npm install
```

#### Step 3: Create Environment Configuration (if needed)

Create a `.env` file in the frontend directory with your Supabase configuration:

```env
VITE_SUPABASE_URL=your-supabase-url
VITE_SUPABASE_ANON_KEY=your-supabase-key
```

#### Step 4: Run the Development Server

```bash
npm run dev
```

The frontend will start on `http://localhost:5173` (or another available port)

## 📝 Available Scripts

### Backend Scripts
- `mvnw clean install` - Build the project
- `mvnw spring-boot:run` - Run the application
- `mvnw test` - Run tests

### Frontend Scripts
- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run lint` - Run ESLint
- `npm run preview` - Preview production build

## 🔌 API Endpoints

The backend provides the following main endpoints:

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user
- `POST /api/auth/logout` - Logout user

### Jobs
- `GET /api/jobs` - Get all jobs
- `POST /api/jobs` - Create a new job
- `GET /api/jobs/{id}` - Get job details
- `PUT /api/jobs/{id}` - Update a job
- `DELETE /api/jobs/{id}` - Delete a job

## 🔐 Security Features

- **JWT Authentication**: Token-based authentication for API security
- **Spring Security**: Role-based access control
- **CORS Configuration**: Configured for frontend-backend communication
- **Password Encryption**: Secure password storage

## 📱 Frontend Pages

- **Login Page** (`/login`) - User authentication
- **Dashboard** (`/dashboard`) - Main application interface
- Navigation with React Router for seamless user experience

## 💾 Database Schema

The application uses the following main entities:

### User Entity
```
- id (Primary Key)
- username (Unique)
- email (Unique)
- password (Encrypted)
- createdAt
- updatedAt
```

### Job Entity
```
- id (Primary Key)
- title
- description
- company
- location
- salary
- createdBy (Foreign Key to User)
- createdAt
- updatedAt
```

## 🔍 Troubleshooting

### Backend Won't Start
1. Verify Java 21 is installed: `java -version`
2. Check database connection in `application.properties`
3. Ensure PostgreSQL/Supabase is accessible
4. Check for port 8080 conflicts

### Frontend Won't Load
1. Ensure Node.js is installed: `node -v`
2. Delete `node_modules` and run `npm install` again
3. Clear browser cache or use incognito mode
4. Check that port 5173 is available

### CORS Errors
- The backend has CORS configuration in `security/config/CorsConfig.java`
- Ensure frontend URL is whitelisted in the CORS settings

### Database Connection Errors
- Verify Supabase credentials in `application.properties`
- Check network connectivity to database host
- Ensure firewall allows database connections

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://react.dev/)
- [Vite Documentation](https://vitejs.dev/)
- [Supabase Documentation](https://supabase.com/docs)
- [Tailwind CSS Documentation](https://tailwindcss.com/)

## 👥 Contributing

This is a college semester project. For modifications or improvements:

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Document your changes

## 📄 License

This project is part of a college semester assignment.

## 📞 Support

For issues or questions, refer to the project documentation or contact the development team.

---

**Last Updated**: February 2026
