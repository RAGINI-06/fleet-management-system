# 🚚 Fleet Management System (Spring Boot Backend)

A backend system for managing fleets, deliveries, and automated dispatch with route optimization using real-world distance APIs.

---

## 🛠️ Tech Stack
- Java
- Spring Boot
- PostgreSQL
- JPA / Hibernate
- REST APIs
- OSRM API (Route Optimization)
- Maven

---

## ✅ What Has Been Implemented

### 1. Backend Setup
- Spring Boot project initialized
- Connected to PostgreSQL database
- Configured JPA & Hibernate

### 2. Core Entities
- Vehicle
- Driver
- Delivery
- Dispatch

### 3. Relationships
- Delivery → Vehicle (Many-to-One)
- Dispatch → Vehicle, Driver (Many-to-One)
- Dispatch → Deliveries (One-to-Many)

### 4. CRUD APIs
- Vehicle APIs
- Driver APIs
- Delivery APIs
- Dispatch APIs

### 5. Route Optimization Engine
- Implemented greedy (nearest neighbor) algorithm
- Initially used Haversine formula
- Upgraded to OSRM API for real-world road distance

### 6. External API Integration
- Integrated OSRM using RestTemplate
- Parsed JSON responses
- Used actual road distance for optimization

### 7. Dispatch Automation
- Auto-dispatch logic implemented:
  - Fetch unassigned deliveries
  - Optimize delivery sequence
  - Assign vehicle
  - Update delivery status
  - Save dispatch

### 8. State Management
Delivery lifecycle implemented using enum:
- UNASSIGNED → DISPATCHED → IN_TRANSIT → DELIVERED

---

## ⚙️ Current System Capabilities

- Manage fleet data (vehicles, drivers)
- Create and manage deliveries
- Optimize delivery routes
- Automatically assign deliveries to vehicles
- Track delivery states
- Generate dispatch records

---

## 🚧 What is Remaining / In Progress

### 1. Driver Assignment
- Drivers are not yet automatically assigned during dispatch

### 2. Delivery State APIs
- Missing endpoints for:
  - Mark as IN_TRANSIT
  - Mark as DELIVERED

### 3. Error Handling
- Global exception handling not implemented
- Needs `@RestControllerAdvice`

### 4. Validation Layer
- DTOs not fully implemented
- No request validation using `@Valid`

### 5. Swagger Documentation
- API documentation not added yet

### 6. Performance Optimization
- OSRM API called per request pair
- No caching or batching implemented

### 7. Real Dispatch Constraints
- Vehicle capacity not validated
- No time window constraints
- No priority-based delivery handling

### 8. Dockerization
- Dockerfile not created
- Deployment setup pending

---

## 🚀 Future Improvements

- Add driver-vehicle mapping
- Implement caching for distance calculations
- Introduce role-based authentication
- Add pagination & filtering in APIs
- Add logging and monitoring
- Deploy using Docker + cloud platform

---

## ▶️ How to Run

1. Clone the repository
2. Configure PostgreSQL database
3. Update `application.properties`
4. Run the application:

```bash
mvn spring-boot:run
