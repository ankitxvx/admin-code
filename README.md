# Complaint and Bill Management System

A full-stack application with Angular frontend and Spring Boot microservices backend for managing complaints and bills.

## Project Structure

```
├── frontend/                 # Angular application
│   ├── src/app/components/
│   │   ├── admin-complaint-status/    # Complaint management
│   │   ├── admin-add-bill/           # Add new bills
│   │   ├── delete-bill/              # Delete bills
│   │   └── admin-navbar/             # Navigation component
│   └── ...
├── backend/                  # Spring Boot microservices
│   ├── complaint-service/    # Complaint management service (Port 8081)
│   └── bill-service/        # Bill management service (Port 8082)
```

## Features

### Complaint Management
- View all complaints with status
- Update complaint status (Pending, In Progress, Resolved, Closed)
- CRUD operations for complaints
- Real-time status updates

### Bill Management
- Add new bills with automatic calculation
- Delete bills by ID
- Payment status management
- Bill acknowledgment with generated ID

## Technology Stack

### Frontend
- **Angular 15** - Frontend framework
- **TypeScript** - Programming language
- **Bootstrap CSS** - Styling (custom CSS)
- **HttpClient** - API communication
- **Reactive Forms** - Form handling

### Backend
- **Spring Boot 3.1** - Backend framework
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database for development
- **Maven** - Build tool
- **Java 17** - Programming language

## Getting Started

### Prerequisites
- Node.js (v16 or higher)
- Angular CLI (`npm install -g @angular/cli`)
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

#### 1. Start Backend Services

**Complaint Service (Port 8081):**
```cmd
cd backend\complaint-service
mvnw spring-boot:run
```

**Bill Service (Port 8082):**
```cmd
cd backend\bill-service
mvnw spring-boot:run
```

#### 2. Start Frontend Application

```cmd
cd frontend
npm install
ng serve
```

The Angular application will be available at `http://localhost:4200`

### Default Routes

- `/admin/complaints` - Complaint status management
- `/admin/add-bill` - Add new bills
- `/admin/delete-bill` - Delete bills

## API Documentation

### Complaint Service (http://localhost:8081)
- `GET /api/complaints` - Get all complaints
- `GET /api/complaints/{id}` - Get complaint by ID
- `POST /api/complaints` - Create complaint
- `DELETE /api/complaints/{id}` - Delete complaint
- `PUT /api/complaints/{id}/status` - Update status
- `GET /api/complaints/status` - Get available statuses

### Bill Service (http://localhost:8082)
- `GET /api/bill` - Get all bills
- `GET /api/bill/{id}` - Get bill by ID
- `POST /api/bill` - Create bill (returns created bill with ID)
- `DELETE /api/bill/{id}` - Delete bill
- `PUT /api/bill/pay/{id}` - Mark bill as paid

## Database Access

Both services use H2 in-memory databases accessible via web console:

- **Complaint DB**: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:complaintdb`
  - Username: `sa`, Password: `password`

- **Bill DB**: http://localhost:8082/h2-console
  - JDBC URL: `jdbc:h2:mem:billdb`
  - Username: `sa`, Password: `password`

## API Documentation (Swagger UI)

Both backend services include interactive API documentation:

- **Complaint Service Swagger UI**: http://localhost:8081/swagger-ui.html
- **Bill Service Swagger UI**: http://localhost:8082/swagger-ui.html

The Swagger UI provides:
- Interactive API testing interface
- Complete request/response documentation
- Schema definitions for all data models
- Example values for all parameters

## Development Notes

- CORS is enabled for both backend services to allow Angular frontend access
- The frontend uses port 4200, complaint service uses 8081, bill service uses 8082
- All API calls are configured to work with these default ports
- H2 databases are reset on each application restart (in-memory)

## Future Enhancements

- Add authentication and authorization
- Implement persistent database (MySQL/PostgreSQL)
- Add email notifications for complaint status changes
- Implement bill payment gateway integration
- Add reporting and analytics features
- Add unit and integration tests