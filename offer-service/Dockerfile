# https://hub.docker.com/_/amazoncorretto
FROM amazoncorretto:21-alpine3.23
WORKDIR /app
COPY build/libs/offer-service-0.0.1.jar offer-service.jar
ENTRYPOINT ["java", "-jar", "offer-service.jar"]