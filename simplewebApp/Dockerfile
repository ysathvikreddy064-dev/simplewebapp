FROM openjdk:26-jdk
COPY target/web-app.jar /tmp/web-app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "/tmp/web-app.jar"]
