# 🏥 Sistema de Gestión Hospitalaria - API Documentation

## 📋 Descripción
Sistema backend para gestión de atenciones médicas con autenticación JWT y control de roles.

## 🚀 Tecnologías
- **Java 17** + **Spring Boot 3.2.x**
- **Spring Security** + **JWT**
- **Spring Data JPA** + **PostgreSQL**
- **Maven**

## 🔐 Autenticación
El sistema usa JWT (JSON Web Tokens) para autenticación. Incluye el token en el header `Authorization: Bearer {token}`

### Usuarios por Defecto
| Rol | Usuario | Contraseña | Permisos |
|-----|---------|------------|----------|
| 👑 ADMIN | `admin` | `admin123` | Acceso total |
| 👨‍⚕️ MÉDICO | `medico` | `medico123` | Crear/modificar atenciones |
| 👤 PACIENTE | `paciente` | `paciente123` | Ver sus atenciones |

---

## 📚 Endpoints de la API

### 🔐 Autenticación

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "usuario",
  "password": "contraseña"
}
