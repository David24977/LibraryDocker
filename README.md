# libraryDocker - API de Gestión de Biblioteca con IA

¡Bienvenido a **libraryDocker**! Esta es una API REST robusta desarrollada para la gestión eficiente de libros, usuarios y préstamos, potenciada con capacidades de **Inteligencia Artificial**. El proyecto ha sido diseñado bajo principios de **arquitectura limpia**, separando estrictamente las entidades de la base de datos de la capa de presentación mediante el uso de **DTOs (Data Transfer Objects)** para garantizar la máxima seguridad y el desacoplamiento.

Gracias a la integración de **Spring AI**, la API se conecta de forma nativa con **Groq** utilizando el modelo de lenguaje de ultra-baja latencia `llama-3.1-8b-instant`, permitiendo añadir funcionalidades inteligentes al sistema de gestión de la biblioteca.

Toda la infraestructura está completamente contenedorizada, lo que permite desplegar la aplicación, su base de datos y sus integraciones con un único comando.

---

## Tecnologías Utilizadas

*   **Backend:** Java 21 / Spring Boot 3.5.11 (Spring Data JPA, Spring Web, Spring AI)
*   **Inteligencia Artificial:** Spring AI integrado con el proveedor **Groq** (Modelo: `llama-3.1-8b-instant`)
*   **Base de Datos:** PostgreSQL
*   **Contenedorización:** Docker & Docker Compose
*   **Gestión de Dependencias:** Maven

---

## Arquitectura y Buenas Prácticas

*   **Integración de LLMs en Backend:** Implementación de servicios de Inteligencia Artificial utilizando Spring AI para interactuar con la API de Groq de forma optimizada y asíncrona.
*   **Seguridad en la API:** Uso estricto de DTOs para evitar la exposición directa de las entidades JPA en los endpoints y proteger el modelo de datos.
*   **Lógica de Negocio Centralizada:** Las transformaciones de datos, validaciones y el formateo de prompts hacia la IA se procesan exclusivamente en la capa de `Service`.
*   **Persistencia Segura y Aislamiento:** Integración con PostgreSQL y almacenamiento de claves de API críticas gestionadas mediante variables de entorno aisladas localmente.

---

## Cómo Ejecutar el Proyecto en Local

### Requisitos Previos
*   Docker y Docker Compose instalados en el sistema.
*   Una API Key válida de [Groq](https://console.groq.com/).
### Pasos para el Despliegue

1. **Clonar el repositorio:**
   ```
   git clone: https://github.com/David24977/libraryDocker.git
   cd libraryDocker
   ```
2. **Configurar las credenciales:**
   ````
   DB_USER=tu_usuario_postgres
   DB_PASSWORD=tu_contraseña_segura
   GROQ_API_KEY=tu_gsk_api_key_de_groq_aquí
   ````
3. **Levantar el entorno completo:**
   Ejecuta el siguiente comando para compilar el código fuente, generar la imagen de la API y levantar tanto el contenedor de PostgreSQL como el de Spring Boot:
   ```bash
   docker-compose up --build
   ```
   Una vez finalizado el proceso, la API estará disponible y escuchando en:
   ````
   http://localhost:8080
   ````
##   Despliegue Rápido desde Docker Hub
   **Si no deseas descargar el código fuente y prefieres probar la aplicación directamente en su versión de producción,** 
   **puedes levantar el entorno utilizando la imagen oficial precompilada en Docker Hub.**

   **Crea un archivo docker-compose.yml en un directorio vacío, asegúrate de tener tu archivo .env configurado,**
   **y ejecuta docker-compose up:**
   ````
   version: '3.8'

services:
  db-container:
    image: postgres:16-alpine
    container_name: library-db
    environment:
      POSTGRES_DB: librarydb
      POSTGRES_USER: ${DB_USER}
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    ports:
      - "5432:5432"
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U ${DB_USER} -d librarydb"]
      interval: 10s
      timeout: 5s
      retries: 5

  library-api:
    image: TU_USUARIO_DOCKER/library-api:v1.0.0
    container_name: library-api-prod
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:postgresql://db-container:5432/librarydb
      - SPRING_DATASOURCE_USERNAME=${DB_USER}
      - SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
      - SPRING_AI_GROQ_API_KEY=${GROQ_API_KEY}
    depends_on:
      db-container:
        condition: service_healthy
   ````

