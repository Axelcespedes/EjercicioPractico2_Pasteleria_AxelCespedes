# Dulce Antojo - Aplicación web para una pastelería

Caso Práctico 2 del curso Desarrollo de Aplicaciones Web y Patrones.
Estudiante: Axel Céspedes

Aplicación web para que los clientes de la pastelería «Dulce Antojo» se registren, consulten el catálogo, armen un carrito y generen pedidos, y para que el personal administrador gestione postres, categorías y usuarios.

## Paquete base

`com.cespedes.pasteleria`, con los subpaquetes `domain`, `repository`, `service`, `controller` y `config`.

## Tecnologías

- Java 21 y Spring Boot (Web, Data JPA, Thymeleaf, Validation, Security, Mail)
- thymeleaf-extras-springsecurity6
- MySQL 8 (base `pasteleria_ventas`)
- Bootstrap 5

## Credenciales de prueba

| Usuario | Clave | Rol |
|---------|-------|-----|
| admin | Admin123* | ADMIN |
| cliente | Cliente123* | CLIENTE |

Base de datos: `pasteleria_ventas`, usuario `usuario_caso_practico_02`, clave `123456`.

## Cómo ejecutar

1. Ejecutar el script de base de datos del enunciado en MySQL.
2. Definir las variables de entorno del correo (las credenciales no se suben al repositorio). En PowerShell:

```powershell
$env:MAIL_USUARIO="usuario_de_mailtrap"
$env:MAIL_CLAVE="clave_de_mailtrap"
```

3. Iniciar la aplicación:

```powershell
./mvnw spring-boot:run
```

4. Abrir `http://localhost:8087/`.

## Funcionalidades

- **Inicio:** horario, ubicación, especialidades, promoción del mes y mapa con `iframe`.
- **Catálogo y consultas:** CRUD de categorías y postres con modal de confirmación. Tres consultas: derivada (postres activos por categoría), JPQL (existencias y rango de precio) y SQL nativa (reporte de ventas, solo ADMIN).
- **Autenticación y roles:** login con usuarios de la base de datos, contraseñas con BCrypt, logout, página de acceso denegado y vistas con `sec:authorize`.
- **Registro y correo:** registro público con validaciones. La cuenta queda inactiva y Spring Mail envía un enlace de activación con token.
- **Usuarios (ADMIN):** listado, edición con roles, activación, desactivación y eliminación.
- **Carrito y pedidos:** el carrito vive en la sesión, valida existencias y calcula subtotal, impuesto, envío y total. El pedido se guarda en una transacción con el precio histórico y descuenta las existencias. Cada cliente solo ve sus propios pedidos.

## Acceso por rol

| Ruta | Acceso |
|------|--------|
| `/`, `/postres/catalogo`, `/consultas/postres`, `/registro/**`, `/login` | Cualquier visitante |
| `/carrito/**`, `/pedidos/mis-pedidos` | CLIENTE |
| `/postres/**`, `/categorias/**`, `/usuarios/**`, `/consultas/reporte` | ADMIN |

## Correo de activación

Captura del correo recibido al registrar un usuario nuevo:

![Correo de activación](docs/correo-activacion.png)