# Cultiv8 REST API with JWT Authentication - Complete Documentation

## Overview
Cultiv8 is now a full REST API with JWT token-based authentication. All controllers have been converted from Spring MVC to REST controllers, returning JSON responses instead of JSP views.

## Base URL
```
http://localhost:8080/api
```

## Authentication
All endpoints (except public ones) require JWT token in the Authorization header:
```
Authorization: Bearer {jwt_token}
```

---

## 1. FARMER ENDPOINTS (`/api/farm`)

### Register Farmer
- **URL**: `/api/farm/register`
- **Method**: `POST`
- **Auth**: No
- **Request Body**:
```json
{
  "name": "John Doe",
  "email": "farmer@example.com",
  "password": "password123",
  "mobile": "9876543210",
  "state": "Maharashtra",
  "city": "Pune",
  "town": "Bhosari",
  "village": "Mahalunge",
  "soiltype": "Black Soil"
}
```
- **Response**: 
```json
{
  "success": true,
  "message": "Farmer registered successfully",
  "farmerId": 1
}
```

### Farmer Login
- **URL**: `/api/farm/login`
- **Method**: `POST`
- **Auth**: No
- **Request Body**:
```json
{
  "email": "farmer@example.com",
  "password": "password123"
}
```
- **Response**:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "username": "John Doe",
  "userId": "1",
  "role": "FARMER",
  "email": "farmer@example.com",
  "message": "Login successful",
  "success": true
}
```

### Get Farmer Profile
- **URL**: `/api/farm/profile/{email}`
- **Method**: `GET`
- **Auth**: Yes (Farmer/Admin)
- **Response**:
```json
{
  "success": true,
  "farmers": [...],
  "enquiries": [...],
  "soilAnalysis": [...],
  "trainings": [...]
}
```

### Update Farmer Profile
- **URL**: `/api/farm/profile/update`
- **Method**: `PUT`
- **Auth**: Yes (Farmer/Admin)
- **Request Body**: FarmerEntity JSON
- **Response**:
```json
{
  "success": true,
  "message": "Profile updated successfully"
}
```

### Get Home Data
- **URL**: `/api/farm/home`
- **Method**: `GET`
- **Auth**: No
- **Response**:
```json
{
  "success": true,
  "products": [...],
  "blogs": [...]
}
```

### Search Products
- **URL**: `/api/farm/products/search?name=rice`
- **Method**: `GET`
- **Auth**: No
- **Response**:
```json
{
  "success": true,
  "products": [...]
}
```

### Submit Enquiry
- **URL**: `/api/farm/enquiry/submit`
- **Method**: `POST`
- **Auth**: Yes
- **Request Body**: EnquiryEntity JSON
- **Response**:
```json
{
  "success": true,
  "message": "Enquiry submitted successfully",
  "enquiryId": 1
}
```

### Submit Training
- **URL**: `/api/farm/training/submit`
- **Method**: `POST`
- **Auth**: Yes
- **Request Body**: TrainingFarmer JSON
- **Response**:
```json
{
  "success": true,
  "message": "Training submitted successfully",
  "trainingId": 1
}
```

### Submit Student Training
- **URL**: `/api/farm/training/student`
- **Method**: `POST`
- **Auth**: Yes
- **Request Body**: TrainingStudent JSON

### Submit Contact Details
- **URL**: `/api/farm/contact/submit`
- **Method**: `POST`
- **Auth**: No
- **Request Body**: ContactEntity JSON

### Submit Soil Analysis
- **URL**: `/api/farm/soil/submit`
- **Method**: `POST`
- **Auth**: Yes
- **Request Body**: SoilAnalysisEnitty JSON
- **Response**:
```json
{
  "success": true,
  "message": "Soil analysis submitted successfully",
  "soilId": 1
}
```

### Withdraw Soil Request
- **URL**: `/api/farm/soil/{id}`
- **Method**: `DELETE`
- **Auth**: Yes
- **Response**:
```json
{
  "success": true,
  "message": "Soil analysis request withdrawn successfully"
}
```

### Get Soil Analysis
- **URL**: `/api/farm/soil/{email}`
- **Method**: `GET`
- **Auth**: No
- **Response**:
```json
{
  "success": true,
  "soilAnalyses": [...]
}
```

### Get All Agroagencies
- **URL**: `/api/farm/agroagencies`
- **Method**: `GET`
- **Auth**: No
- **Response**:
```json
{
  "success": true,
  "agroagencies": [...]
}
```

### Get Enquiries
- **URL**: `/api/farm/enquiries`
- **Method**: `GET`
- **Auth**: Yes (Admin)
- **Response**:
```json
{
  "success": true,
  "enquiries": [...]
}
```

### Get Farmer Trainings
- **URL**: `/api/farm/trainings/farmer`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Get Student Trainings
- **URL**: `/api/farm/trainings/student`
- **Method**: `GET`
- **Auth**: Yes (Admin)

---

## 2. AGROAGENCY ENDPOINTS (`/api/agro`)

### Register Agroagency
- **URL**: `/api/agro/register`
- **Method**: `POST` (multipart/form-data)
- **Auth**: No
- **Request Fields**:
  - `agroagency`: AgroEntity (JSON)
  - `certificate`: File (optional)
- **Request Body Example**:
```json
{
  "name": "Green Agro Ltd",
  "email": "agro@example.com",
  "password": "password123",
  "phone": "9876543210",
  "address": "123 Main St",
  "city": "Mumbai",
  "state": "Maharashtra"
}
```
- **Response**:
```json
{
  "success": true,
  "message": "Agroagency registered successfully. Awaiting admin approval.",
  "agroId": 1
}
```

### Agroagency Login
- **URL**: `/api/agro/login`
- **Method**: `POST`
- **Auth**: No
- **Request Body**:
```json
{
  "email": "agro@example.com",
  "password": "password123"
}
```
- **Response**:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "username": "Green Agro Ltd",
  "userId": "1",
  "role": "AGROAGENCY",
  "email": "agro@example.com",
  "message": "Login successful",
  "success": true
}
```

### Get Agroagency Profile
- **URL**: `/api/agro/profile/{email}`
- **Method**: `GET`
- **Auth**: Yes

### Update Agroagency Profile
- **URL**: `/api/agro/profile/update`
- **Method**: `PUT`
- **Auth**: Yes

### Add Product
- **URL**: `/api/agro/product/add`
- **Method**: `POST`
- **Auth**: Yes (Agroagency)
- **Request Body**: Product JSON

### Get Products by Agroagency
- **URL**: `/api/agro/products/{agroId}`
- **Method**: `GET`
- **Auth**: No

### Update Product
- **URL**: `/api/agro/product/{id}`
- **Method**: `PUT`
- **Auth**: Yes (Agroagency)

### Delete Product
- **URL**: `/api/agro/product/{id}`
- **Method**: `DELETE`
- **Auth**: Yes (Agroagency)

### Get All Products
- **URL**: `/api/agro/products`
- **Method**: `GET`
- **Auth**: No

### Search Products
- **URL**: `/api/agro/products/search?name=fertilizer`
- **Method**: `GET`
- **Auth**: No

### Get All Agroagencies
- **URL**: `/api/agro/all`
- **Method**: `GET`
- **Auth**: No

### Get Statistics
- **URL**: `/api/agro/stats`
- **Method**: `GET`
- **Auth**: No

### Get Home Data
- **URL**: `/api/agro/home`
- **Method**: `GET`
- **Auth**: No

---

## 3. ADMIN ENDPOINTS (`/api/admin`)

### Admin Login
- **URL**: `/api/admin/login`
- **Method**: `POST`
- **Auth**: No
- **Request Body**:
```json
{
  "email": "admin",
  "password": "admin123"
}
```
- **Subadmin Login** (same endpoint):
```json
{
  "email": "subadmin@example.com",
  "password": "password123"
}
```

### Get Dashboard
- **URL**: `/api/admin/dashboard`
- **Method**: `GET`
- **Auth**: Yes (Admin)
- **Response**:
```json
{
  "success": true,
  "totalFarmers": 50,
  "totalProducts": 120,
  "totalAgroagencies": 15
}
```

### Get All Farmers
- **URL**: `/api/admin/farmers`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Get All Products
- **URL**: `/api/admin/products`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Create Blog
- **URL**: `/api/admin/blog`
- **Method**: `POST`
- **Auth**: Yes (Admin)
- **Request Body**: Blog JSON

### Get All Blogs
- **URL**: `/api/admin/blogs`
- **Method**: `GET`
- **Auth**: No

### Delete Blog
- **URL**: `/api/admin/blog/{id}`
- **Method**: `DELETE`
- **Auth**: Yes (Admin)

### Get Farmer Trainings
- **URL**: `/api/admin/trainings/farmer`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Get Student Trainings
- **URL**: `/api/admin/trainings/student`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Get Enquiries
- **URL**: `/api/admin/enquiries`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Get All Agroagencies
- **URL**: `/api/admin/agroagencies`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Approve Agroagency
- **URL**: `/api/admin/agroagency/{id}/approve`
- **Method**: `PUT`
- **Auth**: Yes (Admin)
- **Response**:
```json
{
  "success": true,
  "message": "Agroagency approved successfully"
}
```

### Reject Agroagency
- **URL**: `/api/admin/agroagency/{id}/reject`
- **Method**: `PUT`
- **Auth**: Yes (Admin)

### Create Subadmin
- **URL**: `/api/admin/subadmin`
- **Method**: `POST`
- **Auth**: Yes (Admin)
- **Request Body**: SubadminEntity JSON

### Get All Subadmins
- **URL**: `/api/admin/subadmins`
- **Method**: `GET`
- **Auth**: Yes (Admin)

### Delete Subadmin
- **URL**: `/api/admin/subadmin/{id}`
- **Method**: `DELETE`
- **Auth**: Yes (Admin)

### Get Contact Messages
- **URL**: `/api/admin/contacts`
- **Method**: `GET`
- **Auth**: Yes (Admin)

---

## 4. WEATHER ENDPOINTS (`/api/weather`)

### Get Weather by City
- **URL**: `/api/weather/getWeather?city=Mumbai`
- **Method**: `GET`
- **Auth**: No
- **Response**:
```json
{
  "success": true,
  "weather": {
    "coord": {...},
    "weather": [...],
    "main": {...},
    "wind": {...}
  }
}
```

---

## Error Response Format
All endpoints follow this error format:
```json
{
  "success": "false",
  "message": "Error description"
}
```

---

## HTTP Status Codes
- `200 OK`: Request successful
- `201 Created`: Resource created successfully
- `400 Bad Request`: Invalid request data
- `401 Unauthorized`: Missing or invalid authentication
- `403 Forbidden`: Authenticated but not authorized
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server error

---

## Authentication Header Example
```
GET /api/farm/profile/farmer@example.com HTTP/1.1
Host: localhost:8080
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJmYXJtZXJAZXhhbXBsZS5jb20iLCJyb2xlIjoiRkFSTUVSIiwidXNlcklkIjoiMSIsImlhdCI6MTcxNDc4ODAwMH0...
```

---

## JWT Token Structure
The JWT token contains:
- **Header**: Algorithm (HS512)
- **Payload**:
  - `sub`: Username/Email
  - `role`: User role (FARMER, AGROAGENCY, ADMIN)
  - `userId`: User ID
  - `iat`: Issued at
  - `exp`: Expiration time
- **Signature**: Signed with secret key

---

## Role-Based Access Control
- **Public Endpoints**: No authentication required
- **FARMER**: Can access farmer endpoints and read public data
- **AGROAGENCY**: Can access agroagency endpoints and manage products
- **ADMIN**: Full access to all admin endpoints and dashboard

---

## Testing with cURL

### Register Farmer
```bash
curl -X POST http://localhost:8080/api/farm/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "farmer@example.com",
    "password": "password123",
    "mobile": "9876543210",
    "state": "Maharashtra",
    "city": "Pune"
  }'
```

### Login Farmer
```bash
curl -X POST http://localhost:8080/api/farm/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "farmer@example.com",
    "password": "password123"
  }'
```

### Access Protected Endpoint
```bash
curl -X GET http://localhost:8080/api/farm/profile/farmer@example.com \
  -H "Authorization: Bearer {jwt_token}"
```

---

## Migration Notes
- All Spring MVC views (JSP) have been replaced with JSON responses
- Session-based authentication replaced with JWT tokens
- All endpoints now follow RESTful conventions
- CORS is enabled for all origins
- File uploads still supported (multipart/form-data)

---

## Configuration Files Modified
1. `pom.xml` - Added JWT and Spring Security dependencies
2. `application.properties` - Added JWT and CORS configuration
3. Controllers - All converted to @RestController

---

## Security Considerations
1. Passwords are encoded using BCrypt
2. JWT tokens expire after 24 hours (configurable)
3. CORS headers are set to allow all origins (modify in production)
4. All endpoints are protected by Spring Security
5. Role-based access control is enforced

---

## Next Steps
1. Update frontend to use REST API endpoints
2. Replace session-based requests with JWT authentication
3. Test all endpoints with Postman or similar tool
4. Configure CORS for specific origins in production
5. Implement refresh token mechanism for better security


