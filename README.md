# Temuco Dulce - E-commerce (Módulo 6)

Este proyecto corresponde al entregable final del Módulo 6. Consiste en la migración del e-commerce de pastelería artesanal a **Spring Boot**, implementando un sistema completo de autenticación y autorización con **Spring Security** y persistencia real de datos con **Spring Data JPA** y **PostgreSQL**.

## 🚀 Instrucciones de Ejecución


### Pasos para ejecutar
1. Abra su herramienta de gestión de bases de datos (**pgAdmin 4**).
2. Cree una base de datos vacía llamada `temucodulcedb`.
3. Importe este proyecto en su IDE (Eclipse / VS Code) como un proyecto Maven existente.
4. Abra el archivo `src/main/resources/application.properties` y reemplace `tu_clave_aqui` por su contraseña local de PostgreSQL.
5. Haga clic derecho sobre `AppMvcApplication.java` -> **Run As** -> **Java Application**.
6. El proyecto iniciará un servidor embebido Tomcat en el puerto `8080`. Acceda mediante: `http://localhost:8080/login`.

---

## 🔐 Credenciales de Prueba (DataSeeder)
Al arrancar, la aplicación siembra automáticamente los siguientes datos de prueba si la base de datos está vacía:

* **Administrador:**
  * **Email:** `admin@temucodulce.cl`
  * **Contraseña:** `admin123`
* **Catálogo inicial:** Se insertan 3 productos de repostería automáticamente para su visualización.

---

## 🗺️ Descripción de Rutas y Permisos por Rol

* **Rutas Públicas (Acceso Anónimo):**
  * `/login` : Formulario de inicio de sesión personalizado.
  * `/register` : Formulario de registro de nuevos clientes (asigna rol `CLIENT` automáticamente).
  * `/css/**`, `/js/**` : Recursos estáticos y estilos de Bootstrap.

* **Rutas de Cliente Autenticado (Rol CLIENT):**
  * `/catalogo` : Visualización del catálogo de productos recuperados dinámicamente desde PostgreSQL.

* **Rutas de Administrador (Rol ADMIN):**
  * `/admin/products` : Listado general de productos con opciones de gestión.
  * `/admin/products/nuevo` : Formulario de creación de un pastel.
  * `/admin/products/editar/{id}` : Formulario de edición parametrizado.
  * `/admin/products/eliminar/{id}` : Eliminación física del registro en la base de datos.

---

## 🛠️ Notas de Configuración Técnica
* **Tecnología de Vistas:** Se utilizó de forma consistente **Thymeleaf** integrado con Bootstrap para garantizar interfaces responsivas y renderizado dinámico en el servidor.
* **Capa de Datos (Datasource):** Implementado con **Spring Data JPA** y el pool de conexiones Hikari CP conectado al driver oficial de PostgreSQL. Las tablas se autogeneran gracias a la propiedad `spring.jpa.hibernate.ddl-auto=update`.

**Link**

https://github.com/BenjaminBascur/M6_Ecommerce_Admin.git