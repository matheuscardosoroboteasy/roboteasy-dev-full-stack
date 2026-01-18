FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app

RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser
USER appuser

COPY --from=build /app/target/*.jar app.jar

ENV JWT_SECRET=changeme_please_use_long_secret
ENV SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/app_db
ENV SPRING_DATASOURCE_USERNAME=app_user
ENV SPRING_DATASOURCE_PASSWORD=app_password

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
