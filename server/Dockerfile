# Build stage
FROM docker.io/library/maven:3.9.12-eclipse-temurin-25-alpine AS build
WORKDIR /app

# Copy pom.xml and download dependencies (for caching)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build
COPY src ./src
RUN mvn package -DskipTests

# Runtime stage
FROM docker.io/library/eclipse-temurin:25.0.1_8-jre-ubi10-minimal
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/target/server-1.0-SNAPSHOT.jar app.jar

# Expose the port the app runs on
EXPOSE 8000

# Run the application
CMD ["java", "-jar", "app.jar"]
