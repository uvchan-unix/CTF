FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY build/libs/onepiece-ctf-0.0.1-SNAPSHOT.jar app.jar
COPY . .
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
