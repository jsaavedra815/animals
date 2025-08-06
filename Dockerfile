FROM amazoncorretto:21

WORKDIR /app

COPY build/libs/*.jar nuevo_nombre.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "nuevo_nombre.jar"]