# Exp3 S8 - Pablo Fuentes

Esta entrega corresponde a la semana 8 de Desarrollo Fullstack I.

Incluye dos microservicios:
- ordenes-mascotas
- citas-medicas

## Elementos integrados
- CRUD completo conectado a Oracle
- Respuestas JSON verificables con Postman
- Documentación mediante HATEOAS en ambos controladores
- Pruebas unitarias JUnit en Service y Controller
- Configuración JaCoCo para cobertura
- Dockerfile y docker-compose para despliegue
- Scripts SQL de base de datos

## Nota importante sobre Oracle Cloud
Los proyectos quedan preparados para Oracle Cloud, pero debes agregar manualmente el Wallet real en la carpeta `wallet/` de cada microservicio y completar las variables del archivo `.env.example` antes del despliegue.

## Comandos sugeridos
1. Ejecutar pruebas unitarias
   `mvn clean test`

2. Generar reporte de cobertura
   `mvn clean verify`

3. Generar jar
   `mvn clean package -DskipTests`

4. Ejecutar contenedor local
   `docker compose up --build`

## Validación con Postman
- Ordenes: http://localhost:8080/ordenes
- Citas: http://localhost:8081/citas
