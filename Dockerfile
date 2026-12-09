FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM gcr.io/distroless/java25-debian13:nonroot
WORKDIR /app
COPY --from=build /app/target/projet-ci-cd-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
