# Eureka Server - Discovery Service
FROM maven:3.9-eclipse-temurin-17 as builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -pl eureka-server -am

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/eureka-server/target/*.jar app.jar
EXPOSE 8761
CMD ["java", "-jar", "app.jar"]
