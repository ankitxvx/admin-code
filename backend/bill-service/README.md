# Bill Management Service

This is a Spring Boot microservice for managing bills with full CRUD operations and payment functionality.

## Features

- Create, read, update, and delete bills
- Payment management (PENDING, PAID)
- Bill calculation with due amounts
- RESTful API endpoints
- H2 in-memory database for development
- CORS enabled for Angular frontend

## API Endpoints

### Bills
- `GET /api/bill` - Get all bills
- `GET /api/bill/{id}` - Get bill by ID
- `POST /api/bill` - Create new bill (returns created bill with ID)
- `DELETE /api/bill/{id}` - Delete bill
- `PUT /api/bill/pay/{id}` - Mark bill as paid

## Data Model

```java
public class Bill {
    private int billId;
    private Integer consumerId;
    private double dueAmount;
    private String isPaid;         // "PENDING" or "PAID"
    private double payableAmount;
    private double totalAmount;    // calculated as payableAmount - dueAmount
    private String billingMonth;
}
```

## How to Run

1. Navigate to the bill-service directory:
   ```cmd
   cd backend\bill-service
   ```

2. Run the application using Maven:
   ```cmd
   mvnw spring-boot:run
   ```

3. The service will start on port 8082: `http://localhost:8082`

4. Access H2 console: `http://localhost:8082/h2-console`
   - JDBC URL: `jdbc:h2:mem:billdb`
   - Username: `sa`
   - Password: `password`

5. **Access Swagger UI: `http://localhost:8082/swagger-ui.html`**
   - Interactive API documentation
   - Test API endpoints directly from the browser
   - View request/response schemas

## API Documentation

The service includes comprehensive API documentation via Swagger UI. Once the service is running, visit:
- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8082/api-docs

## Testing the API

You can test the API using tools like Postman or curl:

```bash
# Get all bills
curl http://localhost:8082/api/bill

# Create a new bill
curl -X POST http://localhost:8082/api/bill \
  -H "Content-Type: application/json" \
  -d '{
    "consumerId": 12345,
    "dueAmount": 100.0,
    "payableAmount": 500.0,
    "billingMonth": "September 2025",
    "isPaid": "PENDING"
  }'

# Pay a bill
curl -X PUT http://localhost:8082/api/bill/pay/1

# Delete a bill
curl -X DELETE http://localhost:8082/api/bill/1
```

## Bill Calculation

The total amount is automatically calculated as:
```
totalAmount = payableAmount - dueAmount
```

This represents the net amount after adjusting previous dues.