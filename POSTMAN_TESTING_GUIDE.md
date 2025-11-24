# Browser API & Postman Testing Guide

## What is a Browser API?

A **Browser API** (also called a **REST API** or **Web API**) is an interface that allows your web application (running in a browser) to communicate with a server. In your case, your Spring Boot application exposes REST endpoints that can be called from:

- **Browsers** (using JavaScript's `fetch()` or `XMLHttpRequest`)
- **Postman** (for testing)
- **Mobile apps**
- **Other backend services**

Your JWT authentication API has the following endpoints:
- `POST /api/auth/signup` - Register a new user and get a token
- `POST /api/auth/login` - Login with credentials and get a token
- `GET /api/auth/test` - Test if the API is working

---

## How to Test Token Generation in Postman

### Prerequisites
1. Make sure your Spring Boot application is running on `http://localhost:8080`
2. Open Postman application

---

### Step 1: Test the API is Running

**Request:**
- **Method:** `GET`
- **URL:** `http://localhost:8080/api/auth/test`
- **Headers:** None required

**Expected Response:**
```json
"JWT Auth API is working!"
```

---

### Step 2: Register a New User (Signup) - Generate Token

**Request:**
- **Method:** `POST`
- **URL:** `http://localhost:8080/api/auth/signup`
- **Headers:**
  - `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "username": "testuser",
  "email": "testuser@example.com",
  "password": "password123"
}
```

**Expected Response (Success - Status 200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI6MTYxNjIzOTAyMiwiZXhwIjoxNjE2MzI1NDIyfQ...",
  "type": "Bearer",
  "username": "testuser",
  "email": "testuser@example.com"
}
```

**✅ Token Generated!** The `token` field contains your JWT token.

**Expected Response (Error - Status 400 Bad Request):**
```json
"Error: Username already exists"
```
(This happens if you try to register the same username twice)

---

### Step 3: Login with Existing User - Generate Token

**Request:**
- **Method:** `POST`
- **URL:** `http://localhost:8080/api/auth/login`
- **Headers:**
  - `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "username": "testuser",
  "password": "password123"
}
```

**Expected Response (Success - Status 200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI6MTYxNjIzOTAyMiwiZXhwIjoxNjE2MzI1NDIyfQ...",
  "type": "Bearer",
  "username": "testuser",
  "email": "testuser@example.com"
}
```

**✅ Token Generated!** The `token` field contains your JWT token.

**Expected Response (Error - Status 401 Unauthorized):**
```json
"Error: Invalid username or password"
```

---

## How to Verify Token is Generated

### Method 1: Check Response Body
1. Look at the Postman response body
2. You should see a JSON object with a `token` field
3. The token will be a long string starting with `eyJ...` (base64 encoded)

### Method 2: Check Response Status
- **200 OK** = Token generated successfully
- **400 Bad Request** = Signup failed (e.g., username exists)
- **401 Unauthorized** = Login failed (wrong credentials)

### Method 3: Decode JWT Token (Optional)
You can decode the JWT token to see its contents:
1. Copy the token from the response
2. Go to https://jwt.io
3. Paste the token in the "Encoded" section
4. You'll see the decoded payload with username, issued date, expiration, etc.

---

## Postman Collection Setup (Step-by-Step)

### For Signup Request:
1. Click **"New"** → **"HTTP Request"**
2. Set method to **POST**
3. Enter URL: `http://localhost:8080/api/auth/signup`
4. Go to **Headers** tab:
   - Key: `Content-Type`
   - Value: `application/json`
5. Go to **Body** tab:
   - Select **raw**
   - Select **JSON** from dropdown
   - Paste the JSON body:
   ```json
   {
     "username": "testuser",
     "email": "testuser@example.com",
     "password": "password123"
   }
   ```
6. Click **Send**
7. Check the response - you should see the token!

### For Login Request:
1. Click **"New"** → **"HTTP Request"**
2. Set method to **POST**
3. Enter URL: `http://localhost:8080/api/auth/login`
4. Go to **Headers** tab:
   - Key: `Content-Type`
   - Value: `application/json`
5. Go to **Body** tab:
   - Select **raw**
   - Select **JSON** from dropdown
   - Paste the JSON body:
   ```json
   {
     "username": "testuser",
     "password": "password123"
   }
   ```
6. Click **Send**
7. Check the response - you should see the token!

---

## Using the Token in Subsequent Requests

Once you have the token, you can use it to authenticate other protected endpoints:

1. Copy the token from the response
2. In your next request, go to **Headers** tab
3. Add:
   - Key: `Authorization`
   - Value: `Bearer <your-token-here>`
   (Replace `<your-token-here>` with the actual token)

Example:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## Troubleshooting

### Issue: "Connection refused" or "Could not get response"
- **Solution:** Make sure your Spring Boot application is running on port 8080

### Issue: "404 Not Found"
- **Solution:** Check the URL - it should be `http://localhost:8080/api/auth/signup` or `/login`

### Issue: "400 Bad Request" with validation errors
- **Solution:** Check your JSON body format and ensure all required fields are present:
  - Username: 3-20 characters
  - Email: Valid email format
  - Password: At least 6 characters

### Issue: No token in response
- **Solution:** Check the response status code. If it's 200, the token should be there. If it's 400/401, there was an error.

---

## Quick Test Checklist

- [ ] Application is running on port 8080
- [ ] Test endpoint works: `GET http://localhost:8080/api/auth/test`
- [ ] Signup request returns token (200 OK)
- [ ] Login request returns token (200 OK)
- [ ] Token is a long string starting with `eyJ`
- [ ] Token can be decoded on jwt.io

