# Microservicio de citas médicas

## Endpoints principales
- GET /citas
- GET /citas/{id}
- GET /citas/disponibilidad
- POST /citas
- PUT /citas/{id}
- DELETE /citas/{id}

## Testing
Incluye pruebas unitarias para Service y Controller.

## HATEOAS
Los endpoints GET, POST y PUT retornan enlaces HATEOAS.

## Docker
El proyecto incluye `Dockerfile`, `docker-compose.yml`, `.env.example` y carpeta `wallet/`.
