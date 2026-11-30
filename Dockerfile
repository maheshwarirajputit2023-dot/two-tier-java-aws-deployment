# ========================================================
# Stage 1: Build the Application using Maven & OpenJDK 17
# ========================================================
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and package application
COPY src ./src
RUN mvn clean package -DskipTests

# ========================================================
# Stage 2: Minimal Production JRE Image for AWS EC2
# ========================================================
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Create a non-root system user for security best practice
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Copy JAR from build stage
COPY --from=build /app/target/two-tier-java-aws-deployment-1.0.0.jar app.jar

# Expose backend port
EXPOSE 8080

# Configure JVM flags optimized for containerized environments
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]
