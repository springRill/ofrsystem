# https://hub.docker.com/_/amazoncorretto
FROM amazoncorretto:21-alpine3.23
WORKDIR /app
COPY build/libs/calculation-service-0.0.1.jar calculation-service.jar
ENTRYPOINT ["java", "-jar", "calculation-service.jar"]