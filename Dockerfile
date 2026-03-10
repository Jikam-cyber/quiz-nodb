# Dockerfile pour Spring Boot
# Utilise l'image officielle Java 21
FROM eclipse-temurin:21-jdk-alpine

# Crée un dossier pour l'application dans le conteneur
WORKDIR /app

# Copie le fichier JAR dans le conteneur
COPY target/*.jar app.jar

# Expose le port que Spring Boot utilise
EXPOSE 8080

# Commande pour lancer l'application
ENTRYPOINT ["java","-jar","app.jar"]