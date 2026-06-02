# https://hub.docker.com/_/amazoncorretto
FROM amazoncorretto:21-alpine3.23
WORKDIR /app
COPY build/libs/candidate-service-0.0.1.jar candidate-service.jar
ENTRYPOINT ["java", "-jar", "candidate-service.jar"]