# AeroSense Monitoring & Fleet Assignments API

## Developer

- **Name**: [Your Name]
- **Code**: u20231e795

## What is this?

This is a REST API for managing flight records and drones in the AeroSense ecosystem. It allows you to create flight records and retrieve drone information through simple HTTP requests.

## Key Features

- **Flight Record Registration**: Register flight records with complete information including drone serial number, operation status, altitudes, battery level, and flight state.
- **Drone Management**: Manage drone information including serial number, customer ID, and preferred altitude.
- **Business Rules**: The system ensures data integrity by validating drone serial numbers, altitude ranges, battery levels, and ensuring drones exist before creating flight records.
- **Automatic ID Generation**: Each flight record and drone gets a unique identifier automatically generated when created.
- **Audit Trail**: The system tracks when records are created and last updated.
- **Event-Driven Updates**: When a flight record is created, the system automatically updates the drone's preferred altitude if the target altitude differs.

## API Endpoints

### POST /api/v1/flight-records

Creates a new flight record in the system.

**Request:**
- **Method**: `POST`
- **URL**: `http://localhost:8080/api/v1/flight-records`
- **Content-Type**: `application/json`
- **Headers**: 
  - `Content-Type: application/json`
  - `Accept-Language: en` (optional, supports `en`, `en-US`, `es`, `es-PE`)

**Request Body:**
```json
{
  "droneSerialNumber": "DRN-AX23-FL",
  "operationStatus": "IN_FLIGHT",
  "targetAltitude": 150.0,
  "currentAltitude": 145.5,
  "batteryLevel": 85.5,
  "flightState": "CRUISING",
  "recordedAt": "2024-12-16 14:30:00"
}
```

**Request Fields:**
- `droneSerialNumber` (String, required): Must follow format `DRN-XXXX-YY` where XXXX and YY are alphanumeric characters. Must match an existing drone.
- `operationStatus` (String, required): Must be `IDLE` or `IN_FLIGHT`
- `targetAltitude` (Double, required): Must be between 50.0 and 500.0 meters
- `currentAltitude` (Double, required): Must be a positive value in meters
- `batteryLevel` (Double, required): Must be between 0.0 and 100.0
- `flightState` (String, required): Must be `ASCENDING`, `CRUISING`, or `DESCENDING`
- `recordedAt` (String, required): Must be in format `yyyy-MM-dd HH:mm:ss` and cannot be in the future

**Response Codes:**
- `201 Created`: Flight record created successfully
- `400 Bad Request`: Invalid input or business rule violation
- `404 Not Found`: Drone not found with the provided serial number
- `500 Internal Server Error`: Unexpected server error

**Success Response (201):**
```json
{
  "id": 1,
  "droneSerialNumber": "DRN-AX23-FL",
  "operationStatus": "IN_FLIGHT",
  "targetAltitude": 150.0,
  "currentAltitude": 145.5,
  "batteryLevel": 85.5,
  "flightState": "CRUISING",
  "recordedAt": "2024-12-16 14:30:00"
}
```

**Error Response (400):**
```json
{
  "message": "Validation errors: droneSerialNumber - Drone serial number must be in format DRN-XXXX-YY; targetAltitude - Target altitude must be at least 50.0 meters"
}
```

**Error Response (404):**
```json
{
  "message": "Drone not found with the provided serial number"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/v1/flight-records \
  -H "Content-Type: application/json" \
  -H "Accept-Language: en" \
  -d '{
    "droneSerialNumber": "DRN-AX23-FL",
    "operationStatus": "IN_FLIGHT",
    "targetAltitude": 150.0,
    "currentAltitude": 145.5,
    "batteryLevel": 85.5,
    "flightState": "CRUISING",
    "recordedAt": "2024-12-16 14:30:00"
  }'
```

---

### GET /api/v1/drones

Retrieves all drones registered in the system.

**Request:**
- **Method**: `GET`
- **URL**: `http://localhost:8080/api/v1/drones`
- **Content-Type**: `application/json`
- **Headers**: 
  - `Accept: application/json`
  - `Accept-Language: en` (optional, supports `en`, `en-US`, `es`, `es-PE`)

**Request Parameters:** None

**Response Codes:**
- `200 OK`: Drones retrieved successfully
- `500 Internal Server Error`: Unexpected server error

**Success Response (200):**
```json
[
  {
    "id": 1,
    "serialNumber": "DRN-AX23-FL",
    "customerId": 3,
    "preferredAltitude": 120.0
  },
  {
    "id": 2,
    "serialNumber": "DRN-BQ11-RS",
    "customerId": 5,
    "preferredAltitude": 200.0
  },
  {
    "id": 3,
    "serialNumber": "DRN-CM77-ZP",
    "customerId": 2,
    "preferredAltitude": 150.0
  },
  {
    "id": 4,
    "serialNumber": "DRN-DX90-TQ",
    "customerId": 1,
    "preferredAltitude": 180.0
  }
]
```

**cURL Example:**
```bash
curl -X GET http://localhost:8080/api/v1/drones \
  -H "Accept: application/json" \
  -H "Accept-Language: en"
```

---

## Configuration

### Database Configuration

To configure the database connection, edit the `src/main/resources/application.properties` file:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/aerosense?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

**Configuration Parameters:**
- `spring.datasource.url`: Database connection URL
  - Change `127.0.0.1` to your MySQL server host
  - Change `3306` to your MySQL server port (if different)
  - Change `aerosense` to your desired database name
  - The `createDatabaseIfNotExist=true` parameter will automatically create the database if it doesn't exist
- `spring.datasource.username`: Your MySQL username
- `spring.datasource.password`: Your MySQL password

**Example for remote database:**
```properties
spring.datasource.url=jdbc:mysql://192.168.1.100:3306/aerosense?createDatabaseIfNotExist=true
spring.datasource.username=myuser
spring.datasource.password=mypassword
```

**Example for different database name:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/my_aerosense_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=rootpassword
```

### Server Port Configuration

To change the server port, edit `application.properties`:

```properties
server.port=8080
```

Change `8080` to your desired port number.

---

## How to Run the Project

### Prerequisites

- **Java**: JDK 21 or higher
- **Maven**: 3.6+ (or use the included Maven Wrapper)
- **MySQL**: 8.0+ installed and running
- **Git**: To clone the repository

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd ROpen
git checkout aerosense-exercise
```

### Step 2: Configure Database

1. Edit `src/main/resources/application.properties`
2. Update the database connection settings (see Configuration section above)
3. Ensure MySQL is running and accessible

### Step 3: Build the Project

**Using Maven Wrapper (Recommended):**

On Linux/Mac:
```bash
./mvnw clean install
```

On Windows:
```bash
mvnw.cmd clean install
```

**Using Maven (if installed):**
```bash
mvn clean install
```

### Step 4: Run the Application

**Using Maven Wrapper:**

On Linux/Mac:
```bash
./mvnw spring-boot:run
```

On Windows:
```bash
mvnw.cmd spring-boot:run
```

**Using Maven:**
```bash
mvn spring-boot:run
```

**Using Java directly (after building):**
```bash
java -jar target/eb7344u20231e795-0.0.1-SNAPSHOT.jar
```

### Step 5: Verify the Application

Once the application starts, you should see:
```
Started Pc2Application in X.XXX seconds
```

The application will be available at:
- **API Base URL**: `http://localhost:8080`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **API Docs**: `http://localhost:8080/api-docs`

### Initial Data

The system automatically populates the database with initial drone data when the application starts:
- DRN-AX23-FL (Customer ID: 3, Preferred Altitude: 120.0)
- DRN-BQ11-RS (Customer ID: 5, Preferred Altitude: 200.0)
- DRN-CM77-ZP (Customer ID: 2, Preferred Altitude: 150.0)
- DRN-DX90-TQ (Customer ID: 1, Preferred Altitude: 180.0)

---

## Technical Details

- **Framework**: Spring Boot 3.5.7
- **Java Version**: 21
- **Database**: MySQL 8.0+ (aerosense schema)
- **Architecture**: Domain-Driven Design (DDD) with bounded contexts
- **Patterns**: 
  - CQRS (Command Query Responsibility Segregation)
  - Anti-Corruption Layer (ACL) for cross-bounded context communication
  - Event-driven architecture
- **Features**:
  - Comprehensive error handling with internationalization (i18n)
  - API documentation via Swagger/OpenAPI
  - Automatic database schema generation
  - Audit trail (createdAt, updatedAt)
  - Physical naming strategy (snake_case with pluralized tables)

## API Documentation

Interactive API documentation is available via Swagger UI:
- **URL**: `http://localhost:8080/swagger-ui.html`

This provides:
- Complete API endpoint documentation
- Request/response schemas
- Try-it-out functionality
- Example requests and responses

## Support

For issues or questions, please refer to the project documentation or contact the development team.
