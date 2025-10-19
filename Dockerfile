# Step 1: Use OpenJDK as base image
FROM openjdk:17-jdk-slim

# Step 2: Set working directory
WORKDIR /app

# Step 3: Copy the jar from the build context
COPY target/compound-Intrest-calculator-0.0.1-SNAPSHOT.jar app.jar

# Step 4: Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
