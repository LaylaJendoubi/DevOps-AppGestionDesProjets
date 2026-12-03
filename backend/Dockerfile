# ---------- Étape 1 : build Maven ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
# Tests ignorés ici : ils ont besoin de MySQL, absent pendant le build
RUN mvn -B clean package -DskipTests

# ---------- Étape 2 : image d'exécution légère (Alpine) ----------
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
