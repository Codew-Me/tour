# API Documentation - Tour Guide System

Base URL: `http://localhost:8080/api`

## Tours API

### 1. Create Tour (POST)
**Endpoint:** `POST /api/tours`

**Description:** Creates a new tour package

**Request Body:**
```json
{
  "title": "Bali Beach Paradise",
  "description": "Experience the beautiful beaches and culture of Bali",
  "destination": "Bali, Indonesia",
  "durationDays": 7,
  "price": 1200.00,
  "maxParticipants": 20,
  "startDate": "2025-11-01",
  "imageUrl": "https://example.com/image.jpg"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "title": "Bali Beach Paradise",
  "description": "Experience the beautiful beaches and culture of Bali",
  "destination": "Bali, Indonesia",
  "durationDays": 7,
  "price": 1200.00,
  "maxParticipants": 20,
  "startDate": "2025-11-01",
  "imageUrl": "https://example.com/image.jpg",
  "createdAt": "2025-10-02T10:30:00",
  "updatedAt": "2025-10-02T10:30:00"
}
```

---

### 2. Get All Tours (GET)
**Endpoint:** `GET /api/tours`

**Description:** Retrieves all available tours

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Bali Beach Paradise",
    "description": "Experience the beautiful beaches and culture of Bali",
    "destination": "Bali, Indonesia",
    "durationDays": 7,
    "price": 1200.00,
    "maxParticipants": 20,
    "startDate": "2025-11-01",
    "imageUrl": "https://example.com/image.jpg",
    "createdAt": "2025-10-02T10:30:00",
    "updatedAt": "2025-10-02T10:30:00"
  },
  {
    "id": 2,
    "title": "Tokyo City Explorer",
    "description": "Discover the vibrant city of Tokyo",
    "destination": "Tokyo, Japan",
    "durationDays": 5,
    "price": 1800.00,
    "maxParticipants": 15,
    "startDate": "2025-12-15",
    "imageUrl": "https://example.com/tokyo.jpg",
    "createdAt": "2025-10-02T10:35:00",
    "updatedAt": "2025-10-02T10:35:00"
  }
]
```

**Response:** `204 No Content` (if no tours exist)

---

### 3. Get Tour by ID (GET)
**Endpoint:** `GET /api/tours/{id}`

**Description:** Retrieves a specific tour by its ID

**Path Parameter:**
- `id` (Long) - Tour ID

**Response:** `200 OK`
```json
{
  "id": 1,
  "title": "Bali Beach Paradise",
  "description": "Experience the beautiful beaches and culture of Bali",
  "destination": "Bali, Indonesia",
  "durationDays": 7,
  "price": 1200.00,
  "maxParticipants": 20,
  "startDate": "2025-11-01",
  "imageUrl": "https://example.com/image.jpg",
  "createdAt": "2025-10-02T10:30:00",
  "updatedAt": "2025-10-02T10:30:00"
}
```

**Response:** `404 Not Found` (if tour doesn't exist)

---

### 4. Update Tour (PUT)
**Endpoint:** `PUT /api/tours/{id}`

**Description:** Updates an existing tour

**Path Parameter:**
- `id` (Long) - Tour ID to update

**Request Body:**
```json
{
  "title": "Bali Beach Paradise - Updated",
  "description": "NEW: Experience the beautiful beaches and culture of Bali with extra activities",
  "destination": "Bali, Indonesia",
  "durationDays": 10,
  "price": 1500.00,
  "maxParticipants": 25,
  "startDate": "2025-11-15",
  "imageUrl": "https://example.com/new-image.jpg"
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "title": "Bali Beach Paradise - Updated",
  "description": "NEW: Experience the beautiful beaches and culture of Bali with extra activities",
  "destination": "Bali, Indonesia",
  "durationDays": 10,
  "price": 1500.00,
  "maxParticipants": 25,
  "startDate": "2025-11-15",
  "imageUrl": "https://example.com/new-image.jpg",
  "createdAt": "2025-10-02T10:30:00",
  "updatedAt": "2025-10-02T11:45:00"
}
```

**Response:** `404 Not Found` (if tour doesn't exist)

---

### 5. Delete Tour (DELETE)
**Endpoint:** `DELETE /api/tours/{id}`

**Description:** Deletes a tour from the system

**Path Parameter:**
- `id` (Long) - Tour ID to delete

**Response:** `204 No Content` (successful deletion)

**Response:** `404 Not Found` (if tour doesn't exist)

---

## Bookings API

### 6. Create Booking (POST)
**Endpoint:** `POST /api/bookings`

**Description:** Creates a new booking for a tour

**Request Body:**
```json
{
  "tourId": 1,
  "customerName": "John Doe",
  "customerEmail": "john.doe@email.com",
  "customerPhone": "+1-555-1234",
  "numberOfPeople": 2,
  "totalPrice": 2400.00,
  "status": "PENDING"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "tourId": 1,
  "customerName": "John Doe",
  "customerEmail": "john.doe@email.com",
  "customerPhone": "+1-555-1234",
  "numberOfPeople": 2,
  "totalPrice": 2400.00,
  "bookingDate": "2025-10-02T12:00:00",
  "status": "PENDING"
}
```

---

### Get All Bookings (GET)
**Endpoint:** `GET /api/bookings`

**Description:** Retrieves all bookings

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "tourId": 1,
    "customerName": "John Doe",
    "customerEmail": "john.doe@email.com",
    "customerPhone": "+1-555-1234",
    "numberOfPeople": 2,
    "totalPrice": 2400.00,
    "bookingDate": "2025-10-02T12:00:00",
    "status": "PENDING"
  },
  {
    "id": 2,
    "tourId": 2,
    "customerName": "Jane Smith",
    "customerEmail": "jane.smith@email.com",
    "customerPhone": "+1-555-5678",
    "numberOfPeople": 1,
    "totalPrice": 1800.00,
    "bookingDate": "2025-10-02T13:00:00",
    "status": "CONFIRMED"
  }
]
```

**Response:** `204 No Content` (if no bookings exist)

---

### Get Booking by ID (GET)
**Endpoint:** `GET /api/bookings/{id}`

**Description:** Retrieves a specific booking

**Path Parameter:**
- `id` (Long) - Booking ID

**Response:** `200 OK`
```json
{
  "id": 1,
  "tourId": 1,
  "customerName": "John Doe",
  "customerEmail": "john.doe@email.com",
  "customerPhone": "+1-555-1234",
  "numberOfPeople": 2,
  "totalPrice": 2400.00,
  "bookingDate": "2025-10-02T12:00:00",
  "status": "PENDING"
}
```

**Response:** `404 Not Found` (if booking doesn't exist)

---

### Get Bookings by Tour ID (GET)
**Endpoint:** `GET /api/bookings/tour/{tourId}`

**Description:** Retrieves all bookings for a specific tour

**Path Parameter:**
- `tourId` (Long) - Tour ID

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "tourId": 1,
    "customerName": "John Doe",
    "customerEmail": "john.doe@email.com",
    "customerPhone": "+1-555-1234",
    "numberOfPeople": 2,
    "totalPrice": 2400.00,
    "bookingDate": "2025-10-02T12:00:00",
    "status": "PENDING"
  }
]
```

---

## Error Responses

### 400 Bad Request
```json
{
  "timestamp": "2025-10-02T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/tours"
}
```

### 404 Not Found
```json
{
  "timestamp": "2025-10-02T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Tour not found with id: 999",
  "path": "/api/tours/999"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2025-10-02T12:00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred",
  "path": "/api/tours"
}
```

---

## Testing with cURL

### Create a Tour
```bash
curl -X POST http://localhost:8080/api/tours \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Tour",
    "description": "A test tour",
    "destination": "Test Location",
    "durationDays": 3,
    "price": 500.00,
    "maxParticipants": 10,
    "startDate": "2025-11-01",
    "imageUrl": "https://example.com/test.jpg"
  }'
```

### Get All Tours
```bash
curl http://localhost:8080/api/tours
```

### Get Tour by ID
```bash
curl http://localhost:8080/api/tours/1
```

### Update Tour
```bash
curl -X PUT http://localhost:8080/api/tours/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Tour",
    "description": "Updated description",
    "destination": "Updated Location",
    "durationDays": 5,
    "price": 750.00,
    "maxParticipants": 15,
    "startDate": "2025-12-01",
    "imageUrl": "https://example.com/updated.jpg"
  }'
```

### Delete Tour
```bash
curl -X DELETE http://localhost:8080/api/tours/1
```

### Create Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "tourId": 1,
    "customerName": "Test User",
    "customerEmail": "test@example.com",
    "customerPhone": "+1-555-0000",
    "numberOfPeople": 2,
    "totalPrice": 1000.00,
    "status": "PENDING"
  }'
```

### Get All Bookings
```bash
curl http://localhost:8080/api/bookings
```

---

## Notes

- All endpoints support CORS for cross-origin requests
- All timestamps are in ISO-8601 format
- Prices are in decimal format with 2 decimal places
- Date format for `startDate`: `YYYY-MM-DD`
- All IDs are auto-generated Long values
- Status values: `PENDING`, `CONFIRMED`, `CANCELLED`

