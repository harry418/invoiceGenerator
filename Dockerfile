FROM eclipse-temurin:17-jdk-alpine

LABEL authors="harit"

# Set working directory
WORKDIR /app

# Copy built jar from target folder
COPY target/invoice-generator-*.jar app.jar

# Expose port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
