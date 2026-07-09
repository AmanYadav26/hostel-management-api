FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

COPY target/*.jar hostel-app.jar

# Step 4: Inform Docker that the container listens on port 8080 at runtime
EXPOSE 8080

# Step 5: The command to run your Spring Boot application inside the container
ENTRYPOINT ["java", "-jar", "hostel-app.jar"]