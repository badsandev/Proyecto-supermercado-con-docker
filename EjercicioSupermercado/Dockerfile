FROM eclipse-temurin:17-jdk
ARG JAR_FILE=target/EjercicioSupermercado-0.0.1.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","app.jar"]
