# Documentation RESTful API System Booking Service Bike Admin

# Login
**Endpoint:** `/api/auth/login`  
**Method:** `POST`

### Request
```json
{
  "username": "admin",
  "password": "Admin123"
}
```

### Response Success - 200 OK
```json
{
  "status": "success",
  "message": "Login successful",
  "data": {
    "token": "JWT_Token_Admin"
  }
}
```
### Response Error - 400 Bad Request
```json
{
  "status": "error",
  "message": "Invalid username or password"
}
```
---
## Create Jadwal Template (Admin)
**Endpoint:** `/api/admin/schedules/templates`    
**Method:** `POST`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request
```json
{
  "activeDays": ["MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY"],
  "startTime": "09:00",
  "endTime": "17:00",
  "quotaPerHour": 5,
  "gracePeriodMinutes": 15
}
```
### Response Success - 201 Created
```json
{
  "status": "success",
  "message": "Schedule template created successfully"
}
```
### Response Error - 400 Bad Request
```json
{
  "status": "error",
  "message": "Invalid schedule data"
}
```
---
## Get Jadwal Template (Admin)
**Endpoint:** `/api/admin/schedules/templates`   
**Method:** `GET`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Response Success - 200 ok
```json
{
  "status": "success",
  "data": [
    {
      "id": 1,
      "activeDays": ["MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY"],
      "startTime": "09:00",
      "endTime": "17:00",
      "quotaPerHour": 5,
      "gracePeriodMinutes": 15
    }
  ]
}
```
---
## Update Jadwal Template (Admin)
**Endpoint:** `/api/admin/schedules/templates/{templatesId}`   
**Method:** `PATCH`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request 
```json
{
  "quotaPerHour": 4
}
```
### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Schedule template updated successfully"
}

```
---

## Delete Jadwal Template (Admin)
**Endpoint:** `/api/admin/schedules/templates/{templatesId}`   
**Method:** `DELETE`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Schedule template deleted successfully"
}
```
### Response Error - 400 Bad Request
```json
{
  "status": "error",
  "message": "Invalid request data"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 403 Forbidden
```json
{
  "status": "error",
  "message": "Access Denied"
}
```
### Response Error - 404 Not Found
```json
{
  "status": "error",
  "message": "Resource not found"
}
```


---
## Create Jadwal Override (Admin)
**Endpoint:** `/api/admin/schedules/overrides`   
**Method:** `POST`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request
```json
{
  "date": "2025-01-30",
  "startTime": "10:00",
  "endTime": "15:00",
  "quotaPerHour": 3,
  "isClosed": false
}
```
### Response Success - 201 Created
```json
{
  "status": "success",
  "data": {
      "id": 1,
      "date": "2025-01-30",
      "startTime": "10:00",
      "endTime": "15:00",
      "quotaPerHour": 3,
      "isClosed": false
    }
}
```
### Response Error - 400 Bad Request
```json
{
  "status": "error",
  "message": "Invalid schedule override data"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```

### Response Error - 409 Conflict
```json
{
  "status": "error",
  "message": "Schedule override already exists for this date"
}
```
---
## Get jadwal Override (admin)
**Endpoint:** `/api/admin/schedules/overrides`   
**Method:** `GET`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Response Success - 200 OK
```json
{
  "status": "success",
  "data": [
    {
      "id": 1,
      "date": "2025-01-30",
      "startTime": "10:00",
      "endTime": "15:00",
      "quotaPerHour": 3,
      "isClosed": false
    }
  ]
}
```

### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```



---
## Update Jadwal Override (admin)
**Endpoint:** `/api/admin/schedules/overrides/{overrideId}`   
**Method:** `PATCH`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request
```json
{
  "quotaPerHour": 4
}
```
### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Schedule override updated successfully"
}
```
### Response Error - 400 Bad Request
```json
{
  "status": "error",
  "message": "Invalid override data"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 404 Not Found
```json
{
  "status": "error",
  "message": "Schedule override not found"
}
```
---
## Delete jadwal Override (admin)
**Endpoint:** `/api/admin/schedules/overrides/{overrideId}`   
**Method:** `DELETE`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Schedule override deleted successfully"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 404 Not Found
```json
{
  "status": "error",
  "message": "Schedule override not found"
}
```

---

## Create Service (Admin)
**Endpoint:** `/api/admin/services`   
**Method:** `POST`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request 
```json
{
  "serviceName": "Ganti Lampu Depan",
  "price": 25000,
  "duration": 15
}
```

### Response Success - 201 Created
```json
{
  "status": "success",
  "message": "Service created successfully"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 403 Forbidden
```json
{
  "status": "error",
  "message": "Access denied"
}
```
### Response Error - 409 Conflict
```json
{
  "status": "error",
  "message": "Service already exists"
}
```
### Response Error - 500 Internal Server Error
```json
{
  "status": "error",
  "message": "Failed to create service"
}
```

---
## Get All Service (Admin)
**Endpoint:** `/api/admin/services`   
**Method:** `GET`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Services retrieved successfully",
  "data": [
    {
      "id": 1,
      "serviceName": "Ganti Oli",
      "price": 50000,
      "duration": 30
    },
    {
       "id": 2,
      "serviceName": "Ganti Lampu Depan",
      "price": 25000,
      "duration": 15
    }
  ]
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 403 Forbidden
```json
{
  "status": "error",
  "message": "Access denied"
}
```


---
## Update Service (Admin)
**Endpoint:** `/api/admin/services/{serviceId}`   
**Method:** `PATCH`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request
```json
{
  "price": 60000
}
```
### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Service Update successfully"
}
```
### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```
### Response Error - 403 Forbidden
```json
{
  "status": "error",
  "message": "Access denied"
}
```
### Response Error - 404 Not Found
```json
{
  "status": "error",
  "message": "Service not found"
}
```
### Response Error - 500 Internal Server Error
```json
{
  "status": "error",
  "message": "Failed to create service"
}
```


---
## Delete Service (Admin)
**Endpoint:** `/api/admin/services/{serviceId}`   
**Method:** `DELETE`

### Header
Authorization: Bearer ADMIN_JWT_TOKEN

### Request
```json
{}
```
### Response Success - 200 ok
```json
{
  "status": "success",
  "message": "Service Delete successfully"
}
```
### Response Error - 400 Bad Request 
```json
{
  "status": "error",
  "message": "Service cannot be deleted because it is already used in booking"
}
```










---
## Logout
**Endpoint:** `/api/auth/logout`  
**Method:** `POST`

### Header
Authorization: Bearer JWT_Token

### Request
```json
{}
```

### Response Success - 200 OK
```json
{
  "status": "success",
  "message": "Logout successful"
}
```

### Response Error - 401 Unauthorized
```json
{
  "status": "error",
  "message": "Unauthorized"
}
```






