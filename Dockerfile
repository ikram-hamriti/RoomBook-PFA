# Stage 1: build with Maven and Java 17
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline
COPY src ./src
RUN mvn -B -ntp clean package -DskipTests

# Stage 2: small runtime image
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /src/target/roombook-api-*.jar app.jar
RUN useradd --create-home appuser
USER appuser
ENV PORT=5000
EXPOSE 5000
HEALTHCHECK --interval=15s --timeout=3s --retries=3 CMD ["sh", "-c", "java -version >/dev/null 2>&1"]
ENTRYPOINT ["java", "-jar", "app.jar"]
