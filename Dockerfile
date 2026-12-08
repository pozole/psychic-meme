# Etapa 1: compilar y ejecutar las especificaciones
FROM maven:3.9-eclipse-temurin-25 AS construccion
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B package

# Etapa 2: imagen ligera solo con el JRE
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --no-create-home ahorcado
USER ahorcado
COPY --from=construccion /app/target/ahorcado.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
