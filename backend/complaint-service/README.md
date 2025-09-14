# Complaint Management Service

This is a Spring Boot microservice for managing complaints with full CRUD operations and status management.

## Features

- Create, read, update, and delete complaints
- Status management (Pending, In Progress, Resolved, Closed)
- RESTful API endpoints
- H2 in-memory database for development
- CORS enabled for Angular frontend

## API Endpoints

### Complaints
- `GET /api/complaints` - Get all complaints
- `GET /api/complaints/{id}` - Get complaint by ID
- `POST /api/complaints` - Create new complaint
- `DELETE /api/complaints/{id}` - Delete complaint
- `PUT /api/complaints/{id}/status` - Update complaint status

### Status Management
- `GET /api/complaints/status` - Get all available statuses

## Data Model

```java
public class Complaint {
    private int complaintId;
    private String consumerNumber;
    private String customerName;
    private String mobileNumber;
    private String address;
    private String landmark;
    private String category;
    private String complaintType;
    private String problem;
    private String complaint_status;
}
```

## How to Run

1. Navigate to the complaint-service directory:
   ```cmd
   cd backend\complaint-service
   ```

2. Run the application using Maven:
   ```cmd
   mvnw spring-boot:run
   ```

3. The service will start on port 8081: `http://localhost:8081`

4. Access H2 console: `http://localhost:8081/h2-console`
   - JDBC URL: `jdbc:h2:mem:complaintdb`
   - Username: `sa`
   - Password: `password`

5. **Access Swagger UI: `http://localhost:8081/swagger-ui.html`**
   - Interactive API documentation
   - Test API endpoints directly from the browser
   - View request/response schemas

## API Documentation

The service includes comprehensive API documentation via Swagger UI. Once the service is running, visit:
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/api-docs

## Testing the API

You can test the API using tools like Postman or curl:

```bash
# Get all complaints
curl http://localhost:8081/api/complaints

# Create a new complaint
curl -X POST http://localhost:8081/api/complaints \
  -H "Content-Type: application/json" \
  -d '{
    "consumerNumber": "12345",
    "customerName": "John Doe",
    "mobileNumber": "9876543210",
    "address": "123 Main St",
    "landmark": "Near Park",
    "category": "Electrical",
    "complaintType": "Power Outage",
    "problem": "No power since yesterday"
  }'

# Update complaint status
curl -X PUT http://localhost:8081/api/complaints/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "In Progress"}'
```