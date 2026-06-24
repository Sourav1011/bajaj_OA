# Multi-stage build for optimization
FROM maven:3.9.4-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy pom.xml
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-alpine

WORKDIR /app

# Copy JAR from builder
COPY --from=builder /app/target/bajaj-qualifier-api-1.0.0.jar app.jar

# Health check
HEALTHCHECK --interval=30s --timeout=5s --start-period=10s --retries=3 \
    CMD wget --quiet --tries=1 --spider http://localhost:8080/bfhl || exit 1

EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app.jar"]
