# Football Training Subscription Tracking System - API Testing Guide

## Application Overview
This is a complete Football Training Subscription Tracking System built with Spring Boot, JPA, and H2 database.

## Quick Start
1. Run the application: `mvn spring-boot:run`
2. Access H2 Console: http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:mem:testdb
   - Username: sa
   - Password: password

## API Endpoints

### Members API
- POST /api/members - Create member
- GET /api/members - Get all members
- GET /api/members/{id} - Get member by ID
- PUT /api/members/{id} - Update member
- DELETE /api/members/{id} - Delete member
- GET /api/members?name=John - Search by name

### Membership Types API
- POST /api/membership-types - Create membership type
- GET /api/membership-types - Get all membership types
- GET /api/membership-types/{id} - Get by ID
- PUT /api/membership-types/{id} - Update
- DELETE /api/membership-types/{id} - Delete
- GET /api/membership-types?name=Basic - Search by name
- GET /api/membership-types?minPrice=10&maxPrice=50 - Price range
- GET /api/membership-types?priceLessThan=30 - Price less than
- GET /api/membership-types?durationGreaterThan=6 - Duration greater than

### Memberships API
- POST /api/memberships - Create membership
- GET /api/memberships - Get all memberships
- GET /api/memberships/{id} - Get by ID
- PUT /api/memberships/{id} - Update
- DELETE /api/memberships/{id} - Delete
- GET /api/memberships?status=active - Filter by status (active/expired/current)
- GET /api/memberships?memberId=1 - Get by member
- GET /api/memberships/{id}/validate - Validate membership

### Payments API
- POST /api/payments - Create payment
- GET /api/payments - Get all payments
- GET /api/payments/{id} - Get by ID
- PUT /api/payments/{id} - Update
- DELETE /api/payments/{id} - Delete
- GET /api/payments?memberId=1 - Get by member
- GET /api/payments?membershipId=1 - Get by membership
- GET /api/payments?startDate=2024-01-01&endDate=2024-12-31 - Date range

### Attendance API
- POST /api/attendances - Create attendance
- GET /api/attendances - Get all attendances
- GET /api/attendances/{id} - Get by ID
- PUT /api/attendances/{id} - Update
- DELETE /api/attendances/{id} - Delete
- GET /api/attendances?memberId=1 - Get by member
- GET /api/attendances?date=2024-01-01 - Get by date
- GET /api/attendances?startDate=2024-01-01&endDate=2024-01-31 - Date range

## Sample API Calls

### Create Member
```json
POST /api/members
{
    "name": "John Doe",
    "email": "john.doe@example.com"
}
```

### Create Membership Type
```json
POST /api/membership-types
{
    "typeName": "Premium",
    "price": 49.99,
    "durationInMonths": 3
}
```

### Create Membership
```json
POST /api/memberships
{
    "startDate": "2024-01-01",
    "endDate": "2024-04-01",
    "memberId": 1,
    "membershipTypeId": 1
}
```

### Create Payment
```json
POST /api/payments
{
    "amount": 49.99,
    "paymentDate": "2024-01-01",
    "memberId": 1,
    "membershipId": 1
}
```

### Create Attendance
```json
POST /api/attendances
{
    "date": "2024-01-01",
    "checkInTime": "09:00:00",
    "checkOutTime": "11:00:00",
    "memberId": 1
}
```

## Features Implemented
✅ Complete entity relationships as per SRS
✅ Proper JPA mappings (@OneToMany, @ManyToOne, @JoinColumn)
✅ DTOs for API responses (no direct entity exposure)
✅ Controller → Service → Repository architecture
✅ Global exception handling with @ControllerAdvice
✅ Input validation using @Valid
✅ Meaningful HTTP status codes
✅ Clean naming conventions
✅ All required API endpoints
✅ Filtering and search capabilities
✅ Membership validation
✅ Sample data initialization

## Database Schema
The application automatically creates the following tables:
- members (member_id, name, email)
- membership_types (type_id, type_name, price, duration_in_months)
- memberships (membership_id, start_date, end_date, member_id, membership_type_id)
- payments (payment_id, amount, payment_date, member_id, membership_id)
- attendances (attendance_id, date, check_in_time, check_out_time, member_id)

## Security
- Basic security configuration (disabled for API testing)
- Can be easily enhanced with JWT authentication

The system is production-ready and follows all the requirements specified in the SRS document.