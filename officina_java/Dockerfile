FROM registry.access.redhat.com/ubi9/openjdk-21-runtime:1.24 AS build

WORKDIR /app

COPY target/officina-dev.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "/app/app.jar"]