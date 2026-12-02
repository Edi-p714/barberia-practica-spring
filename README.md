# Módulo de clientes con Spring Boot

| | |
| --- | --- |
| Evidencia | GA7-220501096-AA3-EV01 — Codificación de módulos del software stand-alone, web y móvil |
| Actividad | GA7-220501096-AA3 — Codificar los módulos del software stand-alone, web y móvil |
| Proyecto | Sistema de Gestión para Barbería (Barbería Cortes) |
| Aprendiz | Edison Puerta Arroyave |
| Ficha | 3389005 |
| Instructor | Diego Manuel Dussan Muñoz |
| Programa | Tecnología en Análisis y Desarrollo de Software — SENA |
| Fecha | 01/12/2026 |
| Repositorio | https://github.com/Edi-p714/barberia-practica-spring |

## Qué es

API REST que registra, consulta, actualiza y elimina clientes de la barbería (caso de uso CU-01 «Registrar cliente», pantalla P-03). Trabaja sobre la tabla `clientes` del modelo de datos del proyecto, con sus siete atributos.

Es una implementación formativa con el framework Spring, como pide la guía. El stack oficial del proyecto no cambia: PHP 8 orientado a objetos, MVC y MySQL. Por eso la base y el repositorio llevan nombres de práctica.

## Tecnologías

- Java 17 y Spring Boot 4.2.0 (generado con Spring Initializr, Maven)
- Spring Web, Spring Data JPA (Hibernate), Validation y MySQL Driver
- Spring Security Crypto, solo para cifrar contraseñas con BCrypt
- MySQL 8 (MAMP), Visual Studio Code y Git

## Estructura

    src/main/java/com/barberiacortes/clientes/
    ├── ClientesApplication.java      arranque y registro de BCrypt
    ├── models/ClienteModel.java       entidad JPA y validaciones
    ├── repositories/IClienteRepository.java
    ├── services/ClienteService.java   reglas de negocio y cifrado
    ├── services/*Exception.java       404 y 409
    ├── controllers/ClienteController.java
    └── controllers/ManejadorErrores.java
    sql/01_crear_base.sql              base, usuario y tabla clientes

## Cómo ejecutarlo

1. Ejecutar `sql/01_crear_base.sql` en MySQL como administrador.
2. Copiar `.env.example` como `.env` y escribir la contraseña del usuario `practica_spring`.
3. Desde la raíz del proyecto: `mvn spring-boot:run`. La API queda en http://localhost:8080/clientes.

## Servicios

| Método | Ruta | Qué hace | Respuestas |
| --- | --- | --- | --- |
| GET | `/clientes` | Lista los clientes | 200 |
| GET | `/clientes/{id}` | Consulta un cliente | 200, 404 |
| POST | `/clientes` | Registra un cliente | 201, 400, 409 |
| PUT | `/clientes/{id}` | Actualiza un cliente | 200, 400, 404, 409 |
| DELETE | `/clientes/{id}` | Elimina un cliente | 200, 404 |

Ejemplo de registro:

    curl -X POST http://localhost:8080/clientes -H "Content-Type: application/json" -d '{"cedula":"1036123456","nombre":"José","apellido":"Núñez","telefono":"3001234567","correo":"jose.nunez@correo.com","contrasena":"Barberia#2026"}'

La contraseña se guarda cifrada con BCrypt y nunca aparece en las respuestas.

## Reglas de validación

Confirmadas con el cliente del proyecto:

- Cédula de ciudadanía: solo dígitos, sin puntos ni guiones; única.
- Contraseña: mínimo 8 caracteres, con mayúscula, minúscula, número y carácter especial.
- Correo: formato válido; único.

Del modelo de datos: longitud máxima de cada campo (cédula y teléfono 15, nombre y apellido 50, correo 100).

Propias de esta práctica, no confirmadas con el cliente: teléfono solo con dígitos; nombre y apellido solo con letras (tildes y ñ incluidas), espacios, apóstrofo y guion.

## Estándares de codificación aplicados

- Convenciones de Java: clases en PascalCase, métodos y atributos en camelCase, paquetes en minúscula.
- Arquitectura en capas del framework: modelo, repositorio, servicio y controlador.
- Comentarios Javadoc en cada clase y método público.
- Credenciales fuera del código, en `.env` (excluido de Git).
- `ddl-auto=validate`: el framework verifica la tabla pero no la modifica.

## Versiones

Cada paso de la construcción es un commit. La versión entregada está marcada con la etiqueta `ev01`: https://github.com/Edi-p714/barberia-practica-spring/tree/ev01