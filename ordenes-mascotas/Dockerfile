FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/ordenes-mascotas-cloud-0.0.1-SNAPSHOT.jar app.jar
COPY wallet /app/wallet
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
