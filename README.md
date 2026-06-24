# Bajaj Qualifier API

A REST API built with Spring Boot that processes an array of mixed data (numbers, alphabets, special characters) and returns categorized results with computed values.

## Features

- **Data Processing**: Separates numbers, alphabets, and special characters
- **Number Classification**: Identifies even and odd numbers
- **Alphabetic Processing**: Converts alphabets to uppercase
- **Special Character Detection**: Identifies and returns special characters
- **Computation**: Calculates sum of numbers and generates concatenated string with alternating capitalization
- **Comprehensive Testing**: Includes unit tests and integration tests
- **Exception Handling**: Graceful error handling with meaningful responses

## Technology Stack

- **Java 17**
- **Spring Boot 3.1.5**
- **Maven**
- **JUnit 5**
- **Lombok**
- **Jackson**

## Project Structure

```
bajaj_OA/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bajaj/
│   │   │       ├── BajajQualifierApplication.java
│   │   │       ├── controller/
│   │   │       │   └── DataController.java
│   │   │       ├── dto/
│   │   │       │   ├── RequestDto.java
│   │   │       │   └── ResponseDto.java
│   │   │       └── service/
│   │   │           ├── DataProcessingService.java
│   │   │           └── DataProcessingServiceImpl.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/bajaj/
│               ├── controller/
│               │   └── DataControllerTest.java
│               └── service/
│                   └── DataProcessingServiceTest.java
```

## API Endpoint

### POST /bfhl

Processes an array of mixed data and returns categorized results.

**Request:**
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Building the Project

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Build
```bash
cd bajaj_OA
mvn clean package
```

### Run Locally
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## Running Tests

```bash
mvn test
```

### Test Coverage

The project includes 13 comprehensive test cases covering:
- All three examples from the specification
- Only numbers scenario
- Only alphabets scenario
- Empty array scenario
- Mixed special characters and numbers
- Large numbers
- Negative numbers
- Zero handling
- Mixed case alphabets

## Key Logic

### Data Processing

1. **Number Classification**: Items are parsed as numbers and classified as even/odd
2. **Alphabet Extraction**: All alphabetic characters are converted to uppercase
3. **Special Characters**: Non-alphanumeric, non-whitespace characters are collected
4. **Sum Calculation**: All numeric values are summed
5. **Concatenation String**: 
   - All alphabetic characters are concatenated
   - String is reversed
   - Alternating capitalization is applied (first char uppercase, second lowercase, etc.)

### Example - Concatenation String Generation

Input: `["A", "ABCD", "DOE"]`
- Extract characters: `A`, `A`, `B`, `C`, `D`, `D`, `O`, `E`
- Reverse: `E`, `O`, `D`, `D`, `C`, `B`, `A`, `A`
- Apply alternating caps: `E` (upper), `o` (lower), `D` (upper), `d` (lower), `C` (upper), `b` (lower), `A` (upper), `a` (lower)
- Result: `EoDdCbAa`

## DTOs

### RequestDto
```java
{
  "data": List<String>  // Array of mixed data
}
```

### ResponseDto
```java
{
  "is_success": boolean,
  "user_id": String,
  "email": String,
  "roll_number": String,
  "odd_numbers": List<String>,
  "even_numbers": List<String>,
  "alphabets": List<String>,
  "special_characters": List<String>,
  "sum": String,
  "concat_string": String
}
```

## Service Layer

The application follows a service-oriented architecture with:
- **DataProcessingService** interface defining the contract
- **DataProcessingServiceImpl** providing the implementation
- Dependency injection through Spring

## Error Handling

- **Validation**: Request validation through `@Valid` annotation
- **Exception Handling**: Try-catch blocks in service with logging
- **Graceful Degradation**: Returns error response with `is_success: false`
- **CORS Support**: Enabled for cross-origin requests

## Deployment

The application is production-ready and can be deployed to:
- Railway
- Render
- AWS
- Google Cloud
- Azure
- Any platform supporting Java/Spring Boot

### Build JAR
```bash
mvn clean package
```

This creates an executable JAR at `target/bajaj-qualifier-api-1.0.0.jar`

### Run JAR
```bash
java -jar target/bajaj-qualifier-api-1.0.0.jar
```

## Default Configuration

- **Port**: 8080
- **User ID**: john_doe_17091999
- **Email**: john@xyz.com
- **Roll Number**: ABCD123

These values can be modified in `DataProcessingServiceImpl.java`

## Response Status Codes

- **200 OK**: Successful request
- **400 Bad Request**: Invalid JSON or validation error
- **500 Internal Server Error**: Server error

## Example Requests

### Example 1
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

### Example 2
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]}'
```

### Example 3
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A", "ABCD", "DOE"]}'
```

## Logging

Application uses SLF4J with Logback for logging. Debug logs are available in console and can be configured in `application.properties`.

## License

This project is created for Bajaj Qualifier Assessment.
