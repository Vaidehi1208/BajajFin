# Webhook SQL System - Question 2 Implementation

A Spring Boot 3+ application that implements a webhook registration and SQL query submission system with automatic startup execution for the BFHL Webhook Challenge.

## Features

- **Automatic Webhook Registration**: On application startup, automatically sends a POST request to generate webhook credentials
- **JWT Authentication**: Handles JWT access tokens for secure webhook communication
- **Direct SQL Solution Submission**: Submits the predetermined Question 2 SQL solution without question determination logic
- **Webhook Submission**: Submits solutions to webhook URLs using JWT authentication
- **Database Storage**: Stores webhook registrations and SQL submissions in H2 database
- **REST API**: Provides endpoints for manual operations and status checking

## Tech Stack

- **Java 17+**
- **Spring Boot 3.2+**
- **Spring Security** for JWT handling
- **Spring Data JPA** for database operations
- **H2 Database** for in-memory storage
- **Maven** for dependency management
- **RestTemplate** for HTTP requests
- **CommandLineRunner** for startup execution

## SQL Solution (Question 2)

The application automatically submits this SQL solution:

```sql
SELECT 
    e1.EMP_ID,
    e1.FIRST_NAME,
    e1.LAST_NAME,
    d.DEPARTMENT_NAME,
    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT
FROM EMPLOYEE e1
JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID
LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT 
    AND e2.DOB > e1.DOB
GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME
ORDER BY e1.EMP_ID DESC;
```

**Question Description**: Calculate the number of employees who are younger than each employee, grouped by their respective departments.

**Solution Explanation**: This query uses a self-join approach to compare each employee with others in the same department. It joins EMPLOYEE with DEPARTMENT to get department names, then performs a LEFT JOIN with EMPLOYEE again to find younger employees (e2.DOB > e1.DOB) within the same department. The COUNT function counts these younger employees, and GROUP BY ensures the count is per employee. Results are ordered by employee ID in descending order.

## Project Structure

```
src/main/java/com/bajajfin/webhook/
├── WebhookSqlApplication.java          # Main application class with RestTemplate bean
├── config/
│   ├── RestTemplateConfig.java        # RestTemplate configuration
│   └── SecurityConfig.java            # Spring Security configuration
├── controller/
│   └── WebhookController.java         # REST API endpoints
├── dto/
│   ├── WebhookRegistrationRequest.java # Webhook registration request DTO
│   ├── WebhookRegistrationResponse.java # Webhook registration response DTO
│   └── SqlSubmissionRequest.java      # SQL submission request DTO
├── entity/
│   ├── WebhookRegistration.java       # Webhook registration entity
│   └── SqlSubmission.java             # SQL submission entity
├── repository/
│   ├── WebhookRegistrationRepository.java # Webhook registration repository
│   └── SqlSubmissionRepository.java   # SQL submission repository
├── runner/
│   └── WebhookStartupRunner.java      # Startup execution runner
└── service/
    ├── WebhookService.java            # Main webhook business logic
    └── SqlQuestionService.java        # SQL solution provider for Question 2
```

## Configuration

### Application Properties

The application is configured to use the BFHL API endpoints:

```yaml
webhook:
  registration:
    url: https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA
    timeout: 30000
  submission:
    url: https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA
    timeout: 30000
```

### Registration Request

The application sends this registration request:

```json
{
  "name": "John Doe",
  "regNo": "REG12347",
  "email": "john@example.com"
}
```

**Important**: Update these values with your actual details before running the application.

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Building the Application

```bash
# Clone the repository
git clone <repository-url>
cd webhook-sql-system

# Build the project
mvn clean compile

# Create executable JAR
mvn clean package
```

### Running the Application

```bash
# Run with Maven
mvn spring-boot:run

# Or run the JAR file
java -jar target/webhook-sql-system-1.0.0.jar
```

The application will automatically:
1. Start up and register a webhook with the BFHL API
2. Receive webhook URL and JWT access token
3. Submit the Question 2 SQL solution to the webhook endpoint
4. Store the results in the H2 database

## API Endpoints

### Automatic Operations
- **Startup**: Automatic webhook registration and SQL submission

### Manual Operations
- `POST /webhook/register` - Manually trigger webhook registration
- `POST /webhook/submit` - Submit SQL solution manually
- `GET /webhook/registrations` - Get all webhook registrations
- `GET /webhook/submissions` - Get all SQL submissions
- `GET /webhook/health` - Health check endpoint

### Database Console
- **H2 Console**: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:webhookdb`
  - Username: `sa`
  - Password: `password`

## Database Schema

### Webhook Registrations
- `id`: Primary key
- `registration_number`: Registration identifier (REG12347)
- `webhook`: Webhook endpoint URL from API response
- `access_token`: JWT access token from API response
- `status`: Registration status
- `created_at`: Creation timestamp
- `updated_at`: Last update timestamp

### SQL Submissions
- `id`: Primary key
- `registration_number`: Associated registration number
- `sql_query`: The SQL solution query for Question 2
- `question_description`: Question description
- `solution_explanation`: Solution explanation
- `status`: Submission status
- `submitted_at`: Submission timestamp
- `created_at`: Creation timestamp
- `updated_at`: Last update timestamp

## Logging

The application provides detailed logging for:
- Webhook registration process
- SQL solution submission
- API responses and errors
- Database operations

Log levels can be configured in `application.yml`.

## Error Handling

The application includes comprehensive error handling for:
- Network failures during webhook registration
- Invalid responses from webhook endpoints
- Database operation failures
- JWT token validation issues

## Security Features

- **CORS Configuration**: Configurable cross-origin resource sharing
- **JWT Token Handling**: Secure token-based authentication
- **Input Validation**: Request parameter validation
- **SQL Injection Prevention**: Parameterized queries through JPA

## Deployment

### JAR File Deployment
```bash
# Build the JAR
mvn clean package

# Deploy to server
scp target/webhook-sql-system-1.0.0.jar user@server:/path/to/deploy/

# Run on server
java -jar webhook-sql-system-1.0.0.jar
```

### Docker Deployment
```bash
# Build the Docker image
docker build -t webhook-sql-system .

# Run the container
docker run -p 8080:8080 webhook-sql-system
```

## Monitoring and Health Checks

- **Health Endpoint**: `/webhook/health`
- **Database Status**: H2 console access
- **Application Metrics**: Spring Boot Actuator (if added)
- **Log Monitoring**: Structured logging for easy parsing

## Troubleshooting

### Common Issues

1. **Webhook Registration Fails**
   - Check network connectivity
   - Verify API endpoints are accessible
   - Check application logs for detailed error messages

2. **JWT Token Issues**
   - Verify JWT secret configuration
   - Check token expiration settings
   - Ensure proper Bearer token format

3. **Database Connection Issues**
   - Verify H2 database configuration
   - Check database console access
   - Review JPA configuration

### Debug Mode

Enable debug logging in `application.yml`:
```yaml
logging:
  level:
    com.bajajfin.webhook: DEBUG
    org.springframework.web: DEBUG
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request