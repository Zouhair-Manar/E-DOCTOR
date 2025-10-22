# Étape 1 : image de base Java
FROM openjdk:17-jdk-slim

# Étape 2 : argument pour nom du jar (facultatif)
ARG JAR_FILE=target/app.jar

# Étape 3 : copier le jar dans le conteneur
COPY ${JAR_FILE} app.jar

# Étape 4 : exposer le port de l'application Spring Boot
EXPOSE 8080

# Étape 5 : commande pour exécuter l'application
ENTRYPOINT ["java", "-jar", "/app.jar"]
