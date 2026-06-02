# Cloud Gateway - API Gateway
FROM maven:3.9-eclipse-temurin-17 as builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -pl cloud-gateway -am

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/cloud-gateway/target/*.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
