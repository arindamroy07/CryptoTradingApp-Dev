FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/cryptoTrading-0.0.1-SNAPSHOT.jar .
EXPOSE 5454
ENTRYPOINT ["java", "-jar", "/app/cryptoTrading-0.0.1-SNAPSHOT.jar"]
