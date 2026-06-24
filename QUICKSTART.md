# Quick Start Guide

## Prerequisites
- Java 17+
- Maven 3.6+
- Git

## Step-by-Step Setup

### 1. Install Maven (if not installed)

**Windows (using Chocolatey):**
```powershell
choco install maven
```

**Windows (Manual):**
1. Download from https://maven.apache.org/download.cgi
2. Extract to `C:\apache-maven-3.9.4`
3. Add `C:\apache-maven-3.9.4\bin` to PATH
4. Verify: `mvn -version`

**Mac:**
```bash
brew install maven
```

**Linux:**
```bash
sudo apt-get install maven
```

### 2. Navigate to Project
```bash
cd "c:\Users\soura\Desktop\bajaj new\bajaj_OA"
```

### 3. Build Project
```bash
mvn clean package
```

Expected output: `BUILD SUCCESS`

### 4. Run Tests
```bash
mvn test
```

All 13+ tests should pass.

### 5. Run Application Locally
```bash
mvn spring-boot:run
```

Or:
```bash
java -jar target/bajaj-qualifier-api-1.0.0.jar
```

Server will start on: `http://localhost:8080`

### 6. Test API

**Open new terminal/PowerShell:**

```powershell
$headers = @{"Content-Type"="application/json"}
$body = '{"data": ["a", "1", "334", "4", "R", "$"]}'
Invoke-WebRequest -Uri "http://localhost:8080/bfhl" `
  -Method POST `
  -Headers $headers `
  -Body $body | Select-Object -ExpandProperty Content | ConvertFrom-Json
```

Expected response:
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

## Project Structure
```
bajaj_OA/
├── src/
│   ├── main/
│   │   ├── java/com/bajaj/
│   │   │   ├── controller/DataController.java
│   │   │   ├── service/
│   │   │   │   ├── DataProcessingService.java (interface)
│   │   │   │   └── DataProcessingServiceImpl.java (implementation)
│   │   │   ├── dto/
│   │   │   │   ├── RequestDto.java
│   │   │   │   └── ResponseDto.java
│   │   │   └── BajajQualifierApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/bajaj/
│           ├── controller/DataControllerTest.java
│           └── service/DataProcessingServiceTest.java
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── Procfile
├── render.yaml
├── README.md
└── DEPLOYMENT.md
```

## Key Files Explained

| File | Purpose |
|------|---------|
| **pom.xml** | Maven configuration, dependencies |
| **BajajQualifierApplication.java** | Spring Boot entry point |
| **DataController.java** | REST endpoint `/bfhl` |
| **DataProcessingService.java** | Service interface (contract) |
| **DataProcessingServiceImpl.java** | Core business logic |
| **RequestDto.java** | Input data structure |
| **ResponseDto.java** | Output data structure |
| **DataProcessingServiceTest.java** | 13+ unit tests |
| **DataControllerTest.java** | REST endpoint tests |

## API Endpoint

**URL:** `http://localhost:8080/bfhl`  
**Method:** POST  
**Content-Type:** application/json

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

## Common Issues & Solutions

### Issue: "mvn is not recognized"
**Solution:** Add Maven to PATH and restart terminal

### Issue: Tests fail during build
**Solution:** Skip tests: `mvn clean package -DskipTests`

### Issue: Port 8080 in use
**Solution:** Use different port:
```bash
java -jar -Dserver.port=8081 target/bajaj-qualifier-api-1.0.0.jar
```

### Issue: JAVA_HOME not set
**Solution (Windows):**
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```

## Deployment

See [DEPLOYMENT.md](DEPLOYMENT.md) for:
- Render deployment
- Railway deployment
- Heroku deployment
- Docker deployment
- AWS deployment

## Running with Docker

```bash
# Build image
docker build -t bajaj-api .

# Run container
docker run -p 8080:8080 bajaj-api

# Or use docker-compose
docker-compose up --build
```

## Clean Up

```bash
# Remove compiled files
mvn clean

# Delete JAR
rm target/bajaj-qualifier-api-1.0.0.jar
```

## Next Steps

1. **Local Testing:** Run and test the API locally
2. **Choose Hosting:** Pick from Render, Railway, or Heroku
3. **Deploy:** Follow deployment guide
4. **Submit:** Submit the hosted URL at `/bfhl` to the form

## Support

- Refer to [README.md](README.md) for detailed API documentation
- Check [DEPLOYMENT.md](DEPLOYMENT.md) for deployment instructions
- Review test files for usage examples

---

**Ready to deploy?** Jump to [DEPLOYMENT.md](DEPLOYMENT.md)
