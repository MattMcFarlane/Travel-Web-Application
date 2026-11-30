FROM amazoncorretto:17.0.17-al2-native-jdk
COPY target/travel-web-application-0.0.2-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]