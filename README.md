# API STOCK

Aplicación backend desarrollada con Spring Boot para la gestión de productos y stock.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Docker
- Docker Compose
- Bucket4j

---

## Requisitos previos

Antes de ejecutar el proyecto, tener instalado:

- Docker
- Docker Compose

### Verificación de instalación

```bash
docker --version
docker compose version
```

---

## Cómo ejecutar el proyecto

### 1. Clonar repositorio

```bash
git clone https://github.com/thunderChris1/challenge-stock-api.git
cd challenge-stock-api
```

### 2. Ejecutar con Docker Compose

```bash
docker compose up --build
```

---

## Endpoints de la API

### 1. Disminuir stock de un producto

Permite reducir el stock de un producto indicando la cantidad a descontar.

**Endpoint:**

```
POST /api/v1/products/{id}/decrease
```

**Ejemplo con curl:**

```bash
curl --request POST \
  --url http://localhost:8080/api/v1/products/1/decrease \
  --header 'Content-Type: application/json' \
  --data '{
    "quantity": 5
}'
```

**Body:**

```json
{
  "quantity": 5
}
```

---

### 2. Obtener un producto

Permite consultar la información de un producto por su ID.

**Endpoint:**

```
GET /api/v1/products/{id}
```

**Ejemplo con curl:**

```bash
curl --request GET \
  --url http://localhost:8080/api/v1/products/1
```

---

## Pruebas Unitarias
Para la ejecución de las pruebas unitaria ejecutar el comando 

```bash
  mvn test
```
---

## Notas

- El endpoint de disminución valida que exista stock suficiente.
- Si no hay stock suficiente, la API retorna un error.
- El endpoint GET permite verificar el estado actualizado del producto.
