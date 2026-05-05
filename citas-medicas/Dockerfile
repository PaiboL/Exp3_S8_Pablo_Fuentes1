FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/citas-medicas-cloud-0.0.1-SNAPSHOT.jar app.jar
COPY wallet /app/wallet
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]
