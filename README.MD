# Facturación API

API REST desarrollada con Spring Boot para la gestión de facturas comerciales, proveedores y detalles de facturación.

---

## 🚀 Tecnologías utilizadas

- Java 23
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Hibernate

---

## 🧱 Arquitectura

El proyecto sigue una arquitectura en capas:

- Controller → exposición de endpoints REST
- Service → lógica de negocio
- Repository → acceso a datos (JPA)
- Model → entidades de dominio
- DTO → comunicación entre capas
- Enums → reglas de dominio controladas

---

## 🗄️ Base de datos

### Requisitos

- MySQL 8+

### Creación de base de datos

```sql
CREATE DATABASE facturacion_db;
