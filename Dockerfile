FROM eclipse-temurin:23

LABEL version="1.o"

EXPOSE 8086:8086

WORKDIR /app

COPY target/Zomato_Docker-0.0.1-SNAPSHOT.jar /app/Zomato_hub.jar

ENTRYPOINT [ "java","-jar", "Zomato_hub.jar"]