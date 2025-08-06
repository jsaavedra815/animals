# 🐾 Animals Microservice

## Descripción

Este es el microservicio **Animals** que forma parte de un sistema de microservicios de dos componentes para la gestión de información animal. Este proyecto es parte de la arquitectura empresarial desarrollada en PUCE.

### Arquitectura del Sistema

El sistema completo consta de **dos microservicios complementarios**:

1. **Animals Service** (este proyecto) - Almacena y gestiona la información básica de los animales
2. **Foods Service** (contraparte) - Determina qué come cada animal basándose en su tipo de alimentación

### Funcionalidad

Este microservicio se encarga de:
- 📊 Almacenar información detallada de animales (nombre, especie, edad, tipo de alimentación)
- 🔍 Proporcionar endpoints para consultar animales por ID
- 🍃 Filtrar animales por tipo de alimentación (carnívoros, herbívoros, omnívoros)
- 🔗 Servir como fuente de datos para el microservicio de alimentación

## Tecnologías

- **Lenguaje**: Kotlin
- **Framework**: Spring Boot 3.5.4
- **Java Version**: 21
- **Build Tool**: Gradle with Kotlin DSL
- **Containerización**: Docker

## Estructura del Proyecto

```
src/
├── main/
│   ├── kotlin/com/pucetec/animals/
│   │   ├── controllers/     # Controladores REST
│   │   ├── models/         # Modelos de datos y respuestas
│   │   ├── repositories/   # Repositorios de datos
│   │   ├── services/       # Lógica de negocio
│   │   └── exceptions/     # Manejo de excepciones
│   └── resources/
│       └── application.yml # Configuración de la aplicación
```

## API Endpoints

### Base URL: `http://localhost:8080/api/animals`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/` | Obtiene todos los animales |
| GET | `/{id}` | Obtiene un animal por ID |
| GET | `/alimentation/{alimentation}` | Obtiene animales por tipo de alimentación |

### Ejemplos de Uso

```bash
# Obtener todos los animales
curl http://localhost:8080/api/animals

# Obtener un animal específico
curl http://localhost:8080/api/animals/1

# Obtener animales carnívoros
curl http://localhost:8080/api/animals/alimentation/carnivore
```

### Modelo de Datos

```kotlin
data class AnimalResponse(
    val id: Long,
    val name: String,
    val alimentation: String,  // carnivore, herbivore, omnivore
    val species: String,
    val age: Int
)
```

## Configuración y Ejecución

### Requisitos Previos

- Java 21
- Gradle 8.x
- Docker (opcional)

### Ejecución Local

```bash
# Clonar el repositorio
git clone <repository-url>
cd animals

# Ejecutar con Gradle
./gradlew bootRun

# O compilar y ejecutar el JAR
./gradlew build
java -jar build/libs/animals-0.0.1-SNAPSHOT.jar
```

### Ejecución con Docker

```bash
# Construir la imagen
docker build -t animals-service .

# Ejecutar el contenedor
docker run -p 8080:8080 animals-service
```

## Integración con el Sistema

Este microservicio está diseñado para trabajar en conjunto con el **Foods Service**. El flujo típico de integración es:

1. El Animals Service expone información sobre animales y sus tipos de alimentación
2. El Foods Service consulta esta información para determinar qué alimentos son apropiados
3. Los clientes pueden obtener información completa consultando ambos servicios

### Comunicación entre Microservicios

El endpoint `/alimentation/{alimentation}` es especialmente importante para la integración, ya que permite al Foods Service filtrar animales por tipo de alimentación y determinar los alimentos apropiados.

## Puerto de Servicio

- **Puerto por defecto**: 8080
- **Perfil**: development
- **Nombre de aplicación**: animals

## Contribución

Este proyecto forma parte del curso de Arquitectura Empresarial de PUCE. Para contribuir:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -am 'Agrega nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Crea un Pull Request

