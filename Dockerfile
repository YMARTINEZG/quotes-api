FROM maven:3.8-eclipse-temurin-17 as builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests
FROM eclipse-temurin:17-jre-jammy as production
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
ENV DB_USERNAME=dummy
ENV DB_PASSWORD=dummy123
ENV DB_DATABASE=PRACTICAL
ENV DB_HOST=quotes-db
EXPOSE 8080
#ENV EXTERNAL_SVC=localhost
ENTRYPOINT ["java", "-jar", "app.jar"]