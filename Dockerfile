# --- ETAPA 1: Compilación ---
# Usamos una imagen que viene con Maven y Java 21 para compilar
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder

# Directorio de trabajo para la compilación
WORKDIR /build

# Copiamos el pom.xml y el código fuente dentro de Docker
COPY pom.xml .
COPY src ./src

# Ejecutamos el comando de Maven para compilar dentro de Docker
# Usamos -DskipTests para que vaya más rápido saltándose los tests por ahora
RUN mvn clean package -DskipTests


# --- ETAPA 2: Ejecución ---
# Volvemos a usar la imagen súper ligera de Java 21 Alpine para correr la app
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Magia del Multi-stage: Copiamos el .jar generado en la ETAPA 1 (builder)
# hacia nuestra ETAPA 2 limpia.
COPY --from=builder /build/target/libraryDocker-0.0.1-SNAPSHOT.jar app.jar

# Comando de arranque
ENTRYPOINT ["java", "-jar", "app.jar"]