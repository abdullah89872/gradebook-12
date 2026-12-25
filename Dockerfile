FROM eclipse-temurin:17-jre

WORKDIR /app

ARG GIT_SHA=dev
ENV GIT_SHA=${GIT_SHA}

COPY target/gradebook.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]