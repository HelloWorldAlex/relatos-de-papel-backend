# Build stage
FROM maven:3.9-eclipse-temurin-17 as builder
WORKDIR /app

# Copy all microservices
COPY . .

# Build all modules
RUN mvn clean package -DskipTests

# Runtime stage - Eureka Server
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/eureka-server/target/*.jar eureka-server.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "eureka-server.jar"]

# You can create separate dockerfiles for each microservice:
# 1. Eureka Server (8761)
# 2. Cloud Gateway (8080)  
# 3. Books Catalogue (8081)
# 4. Books Payments (8082)
