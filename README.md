# JWT Authentication Project

A simple Spring Boot application for JWT token-based authentication with login and signup functionality.

## Technologies Used

- **Java**: 21
- **Spring Boot**: 3.2.0
- **JJWT**: 0.12.3
- **H2 Database**: In-memory database
- **Maven**: Build tool

## Project Structure

```
src/
├── main/
│   ├── java/com/rossarah/jwt/
│   │   ├── config/
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   └── AuthController.java
│   │   ├── dto/
│   │   │   ├── JwtResponse.java
│   │   │   ├── LoginRequest.java
│   │   │   └── SignupRequest.java
│   │   ├── entity/
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   └── UserRepository.java
│   │   ├── service/
│   │   │   └── UserService.java
│   │   ├── util/
│   │   │   └── JwtUtil.java
│   │   └── JwtAuthApplication.java
│   └── resources/
│       └── application.properties
└── pom.xml
```

## Setup Instructions

1. **Prerequisites**
   - JDK 21 installed
   - Maven 3.6+ installed

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. Test Endpoint
- **URL**: `GET http://localhost:8080/api/auth/test`
- **Description**: Test if the API is working
- **Response**: `"JWT Auth API is working!"`

### 2. Signup (Register)
- **URL**: `POST http://localhost:8080/api/auth/signup`
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "username": "john_doe",
    "email": "john@example.com",
    "password": "password123"
  }
  ```
- **Success Response** (200 OK):
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "username": "john_doe",
    "email": "john@example.com"
  }
  ```

### 3. Login
- **URL**: `POST http://localhost:8080/api/auth/login`
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "username": "john_doe",
    "password": "password123"
  }
  ```
- **Success Response** (200 OK):
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "username": "john_doe",
    "email": "john@example.com"
  }
  ```
- **Error Response** (401 Unauthorized):
  ```json
  "Error: Invalid username or password"
  ```

## Testing with Postman

### Step 1: Test the API
1. Open Postman
2. Create a new GET request
3. URL: `http://localhost:8080/api/auth/test`
4. Click Send
5. You should receive: `"JWT Auth API is working!"`

### Step 2: Signup a New User
1. Create a new POST request
2. URL: `http://localhost:8080/api/auth/signup`
3. Go to Headers tab and add:
   - Key: `Content-Type`, Value: `application/json`
4. Go to Body tab, select `raw` and `JSON`
5. Enter the request body:
   ```json
   {
     "username": "testuser",
     "email": "test@example.com",
     "password": "test123"
   }
   ```
6. Click Send
7. Copy the `token` from the response

### Step 3: Login with Existing User
1. Create a new POST request
2. URL: `http://localhost:8080/api/auth/login`
3. Go to Headers tab and add:
   - Key: `Content-Type`, Value: `application/json`
4. Go to Body tab, select `raw` and `JSON`
5. Enter the request body:
   ```json
   {
     "username": "testuser",
     "password": "test123"
   }
   ```
6. Click Send
7. You should receive a new JWT token

## JWT Token Usage

The generated token can be used for authenticated requests by including it in the Authorization header:

```
Authorization: Bearer <your-token-here>
```

## Configuration

JWT settings can be modified in `src/main/resources/application.properties`:

- `jwt.secret`: Secret key for signing tokens (should be at least 256 bits)
- `jwt.expiration`: Token expiration time in milliseconds (default: 86400000 = 24 hours)

## Notes

- The application uses H2 in-memory database, so data will be lost on restart
- Passwords are encrypted using BCrypt
- JWT tokens expire after 24 hours (configurable)
- The API allows CORS from all origins (configured for development)

