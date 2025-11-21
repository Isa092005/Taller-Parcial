# Taller Parcial - Spring Boot Project

Estructura mínima del proyecto con:
- MySQL (configure usuario/contraseña en application.properties)
- JWT + BCrypt
- Endpoints para autenticación, listar productos, listar comentarios, crear/ver carrito.
- DataInitializer que carga usuarios, 50 productos y 50 comentarios (según PDF).

Run:
1. Crear BD: `CREATE DATABASE taller_parcial CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`
2. Editar `src/main/resources/application.properties` con tu usuario/contraseña MySQL.
3. `mvn clean package` y `mvn spring-boot:run` 
