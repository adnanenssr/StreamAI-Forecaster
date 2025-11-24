# --------------------------------------------------------------------------------
# STAGE 1: BUILD THE APPLICATION (The 'builder' stage)
# This stage compiles the Java source code and packages it into a JAR file.
# --------------------------------------------------------------------------------
FROM maven:3.9.5-eclipse-temurin-17-alpine AS builder

# Set the current working directory inside the container
WORKDIR /app

# Copy the pom.xml file first to cache dependencies.
COPY pom.xml .

# Download dependencies only. If pom.xml doesn't change, this step is cached.
RUN mvn dependency:go-offline

# Copy the rest of the source code
COPY src ./src

# Build the JAR file. The target directory will contain the built JAR.
# We skip tests here to speed up the build process, assuming tests run outside Docker.
RUN mvn clean install -DskipTests

# --------------------------------------------------------------------------------
# STAGE 2: CREATE THE FINAL IMAGE (The lightweight runtime stage)
# This stage copies only the built JAR and the necessary JRE for a small image size.
# --------------------------------------------------------------------------------
FROM eclipse-temurin:17-jre-alpine

# Set the working directory for the final container
WORKDIR /app

# Expose the application port defined in your application.properties (server.port=8089)
EXPOSE 8089

# Copy the built JAR file from the 'builder' stage into the final image.
# We use the final JAR path expected from the Maven build (adjust 'kafka-streaming' if your artifactId is different).
COPY --from=builder /app/target/kafka-streaming-0.0.1-SNAPSHOT.jar app.jar

# Define the command to run the application when the container starts.
ENTRYPOINT ["java", "-jar", "app.jar"]