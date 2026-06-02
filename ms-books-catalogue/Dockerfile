# Books Catalogue Microservice
FROM maven:3.9-eclipse-temurin-17 as builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -pl ms-books-catalogue -am

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/ms-books-catalogue/target/*.jar app.jar
EXPOSE 8081
CMD ["java", "-jar", "app.jar"]
