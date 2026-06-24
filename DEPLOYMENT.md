# Deployment Guide

This guide will help you build, test, and deploy the Bajaj Qualifier API.

## Prerequisites

### 1. Install Java 17 or Higher
- Download from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
- Or use OpenJDK: https://openjdk.java.net/

Verify installation:
```bash
java -version
javac -version
```

### 2. Install Maven

#### Windows
**Option A: Using Chocolatey**
```powershell
choco install maven
```

**Option B: Manual Installation**
1. Download Maven from https://maven.apache.org/download.cgi
2. Extract to a folder, e.g., `C:\apache-maven-3.9.4`
3. Add to PATH environment variable: `C:\apache-maven-3.9.4\bin`
4. Verify: `mvn -version`

#### Mac
```bash
brew install maven
```

#### Linux
```bash
sudo apt-get install maven
```

Or download from https://maven.apache.org/download.cgi

### 3. Verify Maven Installation
```bash
mvn -version
```

## Local Development

### 1. Clone the Repository
```bash
cd c:\Users\soura\Desktop\bajaj\ new
```

### 2. Build the Project
```bash
cd bajaj_OA
mvn clean package
```

This will:
- Download dependencies
- Compile the code
- Run all tests
- Create JAR file at `target/bajaj-qualifier-api-1.0.0.jar`

### 3. Run Locally
```bash
mvn spring-boot:run
```

Or after building:
```bash
java -jar target/bajaj-qualifier-api-1.0.0.jar
```

The API will be available at `http://localhost:8080/bfhl`

### 4. Run Tests Only
```bash
mvn test
```

### 5. Test the API
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

## Deployment Options

### Option 1: Deploy to Render

#### Step 1: Create Account
1. Go to https://render.com
2. Sign up with GitHub/Google account

#### Step 2: Connect GitHub Repository
1. Push your code to GitHub
2. On Render, click "New +" → "Web Service"
3. Connect your GitHub repository
4. Select the repository

#### Step 3: Configure Service
- **Name**: `bajaj-qualifier-api`
- **Environment**: `Java`
- **Build Command**: `mvn clean package -DskipTests`
- **Start Command**: `java -jar target/bajaj-qualifier-api-1.0.0.jar`
- **Instance Type**: Free tier is sufficient
- **Environment Variables**: Add if needed

#### Step 4: Deploy
Click "Deploy Service" and wait for it to complete.

Your API will be available at: `https://bajaj-qualifier-api.onrender.com/bfhl`

---

### Option 2: Deploy to Railway

#### Step 1: Create Account
1. Go to https://railway.app
2. Sign up with GitHub account

#### Step 2: Connect Repository
1. Click "New Project"
2. Select "Deploy from GitHub repo"
3. Authorize and select repository

#### Step 3: Configure
- Railway auto-detects Java project
- Ensure `Procfile` exists (included)
- Set environment: `java` and port: `8080`

#### Step 4: Deploy
Click "Deploy" and monitor the logs.

Your API will be available at: `https://your-project-name.railway.app/bfhl`

---

### Option 3: Deploy to Heroku (Legacy)

#### Step 1: Install Heroku CLI
Windows: https://devcenter.heroku.com/articles/heroku-cli
Mac/Linux: `brew install heroku/brew/heroku`

#### Step 2: Login
```bash
heroku login
```

#### Step 3: Create App
```bash
heroku create bajaj-qualifier-api
```

#### Step 4: Deploy
```bash
git push heroku main
```

#### Step 5: View Logs
```bash
heroku logs --tail
```

Your API will be available at: `https://bajaj-qualifier-api.herokuapp.com/bfhl`

---

### Option 4: Deploy to AWS

#### Option 4a: Elastic Beanstalk
1. Install AWS CLI and EB CLI
2. Configure credentials: `aws configure`
3. Initialize EB: `eb init -p java-17 bajaj-api`
4. Deploy: `eb create`

#### Option 4b: EC2 + Docker
1. Create Dockerfile:
```dockerfile
FROM openjdk:17-slim
COPY target/bajaj-qualifier-api-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```
2. Build and push to ECR
3. Deploy to ECS or EC2

---

### Option 5: Docker Deployment

#### Create Dockerfile
```dockerfile
FROM maven:3.9.4-eclipse-temurin-17 AS builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-alpine
WORKDIR /app
COPY --from=builder /app/target/bajaj-qualifier-api-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

#### Build and Run
```bash
docker build -t bajaj-qualifier-api:1.0 .
docker run -p 8080:8080 bajaj-qualifier-api:1.0
```

---

## Troubleshooting

### Maven Build Issues

**Error: `mvn command not found`**
- Install Maven (see Prerequisites section)
- Add Maven to PATH
- Restart terminal/IDE

**Error: `JAVA_HOME not set`**
```bash
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
```

**Error: Tests failing**
```bash
# Skip tests during build
mvn clean package -DskipTests

# Run tests separately
mvn test
```

**Error: Port 8080 already in use**
```bash
# Use different port
java -jar -Dserver.port=8081 target/bajaj-qualifier-api-1.0.0.jar
```

### Deployment Issues

**Build fails on platform**
- Ensure Java 17 is available
- Check Maven version compatibility
- Verify pom.xml syntax

**API not responding**
- Check logs in deployment platform
- Verify port configuration
- Check for runtime errors

**CORS Issues**
- Already enabled in controller (`@CrossOrigin`)
- Can be customized in controller if needed

---

## Monitoring & Logs

### Local
```bash
# Real-time logs
mvn spring-boot:run -X

# After deployment
java -jar target/bajaj-qualifier-api-1.0.0.jar 2>&1 | tee app.log
```

### Render
Dashboard → Logs tab

### Railway
Railway dashboard → Logs section

### Heroku
```bash
heroku logs --tail
```

---

## API Testing

### Using cURL
```bash
curl -X POST https://your-deployed-api.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

### Using Postman
1. Create new POST request
2. URL: `https://your-deployed-api.com/bfhl`
3. Body (JSON): `{"data": ["a", "1", "334", "4", "R", "$"]}`
4. Send

### Using Python
```python
import requests

url = "https://your-deployed-api.com/bfhl"
payload = {"data": ["a", "1", "334", "4", "R", "$"]}
response = requests.post(url, json=payload)
print(response.json())
```

---

## Performance Optimization

### For Production
1. Set environment to production: `-Dspring.profiles.active=prod`
2. Increase heap size: `-Xmx512m -Xms256m`
3. Enable compression in application-prod.properties:
```properties
server.compression.enabled=true
server.compression.min-response-size=1024
```

---

## Security Considerations

1. **Enable HTTPS**: Platform typically handles this
2. **Rate Limiting**: Can be added via Spring Cloud Gateway
3. **Authentication**: Can be added via Spring Security if needed
4. **Input Validation**: Already implemented in DTOs
5. **Error Messages**: Don't expose sensitive information

---

## Maintenance

### Health Check
```bash
GET https://your-api.com/bfhl
```

### Regular Updates
```bash
# Check for dependency updates
mvn versions:display-dependency-updates

# Update dependencies
mvn versions:use-latest-versions
```

---

## Support Resources

- Spring Boot Docs: https://spring.io/projects/spring-boot
- Maven Docs: https://maven.apache.org/
- Render Docs: https://render.com/docs
- Railway Docs: https://docs.railway.app/
- AWS Docs: https://docs.aws.amazon.com/
