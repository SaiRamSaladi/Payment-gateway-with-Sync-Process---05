FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY . .
RUN ./mvnw package || true
CMD ["java", "-jar", "target/payment-gateway-0.0.1.jar"]
