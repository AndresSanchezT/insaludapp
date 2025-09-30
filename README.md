# 🏥 Sistema de Gestión Hospitalaria - API Documentation

## 📋 Descripción
Sistema backend para gestión de atenciones médicas con autenticación JWT y control de roles.

🚀 Instalación y Ejecución
Clonar el repositorio
Configurar base de datos PostgreSQL
Configurar el archivo application.properties :
- Remplazar username del acceso a Postgresql
- Remplazar contraseña del acceso a Postgresql
- NOMBRE DE LA BASE DE DATOS A CREAR ->  insaludDB


Ejecutar la aplicación:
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

Respuesta:
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "usuario",
  "role": "ADMIN",
  "nombre": "Nombre del usuario"
}
*************************************************************
👥 Gestión de Atenciones
📋 Listar todas las atenciones (Solo ADMIN)
```http
GET /api/atenciones?page=0&size=10
Authorization: Bearer {token_admin}

➕ Crear atención (ADMIN/MÉDICO)
```http
POST /api/atenciones
Authorization: Bearer {token_admin_o_medico}
Content-Type: application/json

{
  "motivo": "Consulta general",
  "fecha": "2024-01-15T10:00:00",
  "estado": "PROGRAMADA",
  "paciente": {"id": 1},
  "empleado": {"id": 1}
}

**************************************************************
✏️ Actualizar atención (ADMIN/MÉDICO)
```http
PUT /api/atenciones/{id}
Authorization: Bearer {token_admin_o_medico}
Content-Type: application/json

{
  "motivo": "Consulta modificada",
  "estado": "REALIZADA"
}
**************************************************************
🗑️ Eliminar atención (Solo ADMIN)
```http
DELETE /api/atenciones/{id}
Authorization: Bearer {token_admin}

*****************************************************************
🔧 Gestión de Entidades Maestras (Solo ADMIN) urlObjetivo = [persona||empleado||especialidad||paciente]
```http
GET    /api/{urlObjetivo}
POST   /api/{urlObjetivo}
PUT    /api/{urlObjetivo}/{id}
DELETE /api/{urlObjetivo}/{id}

EJEMPLOS :
DELETE /api/persona/{1}  (obtiene la persona por id)
GET    /api/empleado    (lista todos los empleados)
*******************************************************************
🛡️ Matriz de Permisos por Rol
Endpoint	                  Método	ADMIN	MÉDICO	PACIENTE
/api/atenciones	            GET      ✅	    ❌	      ❌
/api/atenciones	            POST     ✅	    ✅	      ❌
/api/atenciones/{id}	      PUT	     ✅	    ✅	      ❌
/api/atenciones/{id}	      DELETE	 ✅	    ❌      	❌
/api/atenciones/mias	      GET	     ❌	    ❌      	✅
/api/persona/**	         CUALQUIERA  ✅	    ❌	      ❌
/api/empleado/**	       CUALQUIERA  ✅	    ❌	      ❌
/api/paciente/**	       CUALQUIERA  ✅	    ❌	      ❌
/api/especialidad/**	   C UALQUIERA ✅	    ❌	      ❌

**************************************************************************


