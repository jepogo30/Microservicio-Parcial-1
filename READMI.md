# AndesFin – Microservicio de Simulación de Inversiones

## Descripción del Proyecto

Este proyecto implementa un **microservicio backend** para la fintech ficticia **AndesFin**, cuyo objetivo es permitir la **simulación de inversiones financieras** para clientes minoristas.  
El sistema evalúa combinaciones de productos financieros para **maximizar la ganancia estimada**, respetando el **capital disponible del usuario**, y garantizando **transparencia, trazabilidad y repetibilidad** de los cálculos.

El microservicio permite:
- Consultar usuarios.
- Consultar productos financieros activos.
- Realizar simulaciones de inversión.
- Consultar simulaciones anteriores por usuario.

---

## Arquitectura

La aplicación sigue una **arquitectura de microservicios** con separación por capas:

- **Controller**: exposición de endpoints REST.
- **Service**: lógica de negocio y cálculo de simulaciones.
- **Repository**: acceso a datos mediante JPA.
- **DTO**: transferencia de datos entre capas.
- **Entity**: modelo de persistencia.

### Patrones de Diseño Aplicados
- DTO Pattern  
- Repository Pattern  
- Service Pattern  

---

## Tecnologías Utilizadas

- Java 17  
- Spring Boot  
- Spring Data JPA (Hibernate)  
- PostgreSQL  
- Maven  
- Docker y Docker Compose  
- Lombok  

---

## Base de Datos

- Base de datos relacional: **PostgreSQL**
- Identificadores **UUID**
- ORM: **Hibernate (JPA)**

Al iniciar la aplicación se ejecutan scripts SQL para:
- Crear las tablas.
- Insertar datos iniciales (usuarios y productos financieros).

---

## Ejecución con Docker

### Requisitos
- Docker
- Docker Compose

### Pasos de ejecución

```bash
docker-compose up --build
