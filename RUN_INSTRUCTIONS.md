# How to Run the JWT Authentication Project

## Prerequisites
- ✅ Java 21 (or higher) - You have Java 25 installed
- ✅ Maven 3.6+ - You have Maven 3.9.11 installed

## Step-by-Step Instructions

### 1. Navigate to Project Directory
```bash
cd /Users/rahulkumar/Rossarah-project
```

### 2. Clean and Build the Project
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

**OR** if you prefer to run the JAR file:
```bash
mvn clean package
java -jar target/jwt-auth-project-1.0.0.jar
```

### 4. Verify the Application is Running
Once you see a message like:
```
Started JwtAuthApplication in X.XXX seconds
```

The application is running on: **http://localhost:8080**

### 5. Test the API

#### Option A: Using Postman

**Test Endpoint:**
- Method: `GET`
- URL: `http://localhost:8080/api/auth/test`
- Expected Response: `"JWT Auth API is working!"`

**Signup (Register a new user):**
- Method: `POST`
- URL: `http://localhost:8080/api/auth/signup`
- Headers: 
  - `Content-Type: application/json`
- Body (raw JSON):
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "test123"
}
```
- Expected Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "testuser",
  "email": "test@example.com"
}
```

**Login:**
- Method: `POST`
- URL: `http://localhost:8080/api/auth/login`
- Headers: 
  - `Content-Type: application/json`
- Body (raw JSON):
```json
{
  "username": "testuser",
  "password": "test123"
}
```
- Expected Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "testuser",
  "email": "test@example.com"
}
```

#### Option B: Using cURL

**Test:**
```bash
curl http://localhost:8080/api/auth/test
```

**Signup:**
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "test123"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123"
  }'
```

## Troubleshooting

### If Maven build fails:
1. Make sure Java 21+ is set as JAVA_HOME
2. Check if all dependencies are downloaded: `mvn dependency:resolve`

### If port 8080 is already in use:
- Change the port in `src/main/resources/application.properties`:
  ```
  server.port=8081
  ```

### If you see compilation errors:
- Make sure Lombok is properly configured in your IDE
- Run: `mvn clean compile`

## Quick Start Commands

```bash
# Build and run in one command
mvn clean spring-boot:run

# Or build first, then run
mvn clean package
java -jar target/jwt-auth-project-1.0.0.jar
```

## Notes
- The application uses H2 in-memory database (data resets on restart)
- JWT tokens expire after 24 hours (configurable in application.properties)
- Passwords are encrypted using BCrypt

