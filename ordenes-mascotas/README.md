# Microservicio de órdenes de compra para mascotas

## Endpoints principales
- GET /ordenes
- GET /ordenes/{id}
- GET /ordenes/estado/{id}
- POST /ordenes
- PUT /ordenes/{id}
- DELETE /ordenes/{id}

## Testing
Incluye pruebas unitarias para Service y Controller.

## HATEOAS
Los endpoints GET, POST y PUT retornan enlaces HATEOAS.

## Docker
El proyecto incluye `Dockerfile`, `docker-compose.yml`, `.env.example` y carpeta `wallet/`.
