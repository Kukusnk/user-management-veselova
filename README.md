# User Management API

## Technologies Used

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Maven**
- **Lombok**
- **JUnit 5** & **Mockito**

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher

## Project Structure

```
src/
├── main/
│   ├── java/com/example/usermanagement/
│   │   ├── controller/          # REST controllers
│   │   ├── service/              # Business logic layer
│   │   ├── repository/           # Data access layer
│   │   ├── model/                # JPA entities
│   │   ├── dto/                  # Data Transfer Objects
│   │   ├── exception/            # Custom exceptions and handlers
│   │   └── UserManagementApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/usermanagement/
        ├── service/              # Service unit tests
        └── controller/           # Controller integration tests
```

## Build and Run

### 1. Clone the Repository

```bash
git clone https://github.com/Kukusnk/user-management-veselova.git
cd user-management
```

### 2. Build the Application

```bash
mvn clean package
```

This command will:

- Compile the source code
- Run all tests
- Create an executable JAR file in the `target/` directory

### 3. Run the Application

```bash
java -jar target/UserManagement-0.0.1-SNAPSHOT.jar
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

### 4. Verify the Application

You should see output indicating the application has started successfully:

```
Started UserManagementApplication in X.XXX seconds
```

## API Endpoints

Base URL: `http://localhost:8080/api/users`

### 1. Create a User

**POST** `/api/users`

Creates a new user in the system.

**Request Body:**

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-01-15",
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890"
}
```

**Response:** `201 Created`

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-01-15",
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890",
  "ageInDays": 12366
}
```

**Validation Rules:**

- `firstName` and `lastName`: Required, 1-100 characters
- `dateOfBirth`: Required, must be in the past
- `email`: Optional, must be valid email format
- `phoneNumber`: Optional, 10-15 digits with optional `+` prefix

### 2. Get User by ID

**GET** `/api/users/{id}`

Retrieves a specific user by their ID.

**Response:** `200 OK`

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-01-15",
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890",
  "ageInDays": 12366
}
```

**Error Response:** `404 Not Found`

```json
{
  "timestamp": "2024-10-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found with id: 999",
  "path": "/api/users/999"
}
```

### 3. Update User

**PUT** `/api/users/{id}`

Updates an existing user's information.

**Request Body:**

```json
{
  "firstName": "Jane",
  "lastName": "Smith",
  "dateOfBirth": "1995-05-20",
  "email": "jane.smith@example.com",
  "phoneNumber": "+9876543210"
}
```

**Response:** `200 OK`

```json
{
  "id": 1,
  "firstName": "Jane",
  "lastName": "Smith",
  "dateOfBirth": "1995-05-20",
  "email": "jane.smith@example.com",
  "phoneNumber": "+9876543210",
  "ageInDays": 10710
}
```

### 4. Delete User

**DELETE** `/api/users/{id}`

Deletes a user from the system.

**Response:** `204 No Content`

**Error Response:** `404 Not Found` if user doesn't exist

### 5. Get All Users

**GET** `/api/users`

Retrieves a list of all users.

**Response:** `200 OK`

```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "dateOfBirth": "1990-01-15",
    "email": "john.doe@example.com",
    "phoneNumber": "+1234567890",
    "ageInDays": 12366
  },
  {
    "id": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "dateOfBirth": "1995-05-20",
    "email": "jane.smith@example.com",
    "phoneNumber": "+9876543210",
    "ageInDays": 10710
  }
]
```

## Testing with cURL

### Create a User

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "dateOfBirth": "1990-01-15",
    "email": "john.doe@example.com",
    "phoneNumber": "+1234567890"
  }'
```

### Get All Users

```bash
curl http://localhost:8080/api/users
```

### Get User by ID

```bash
curl http://localhost:8080/api/users/1
```

### Update User

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "dateOfBirth": "1995-05-20",
    "email": "jane.smith@example.com",
    "phoneNumber": "+9876543210"
  }'
```

### Delete User

```bash
curl -X DELETE http://localhost:8080/api/users/1
```

## Running Tests

Run all tests:

```bash
mvn test
```

## Database

The application uses an **in-memory H2 database** that:

- Starts automatically with the application
- Resets on each restart (data is not persisted)
- Can be accessed via H2 Console at http://localhost:8080/h2-console
    - JDBC URL: `jdbc:h2:mem:userdb`
    - Username: `sa`
    - Password: (leave empty)
