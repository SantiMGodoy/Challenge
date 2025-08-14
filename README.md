# Gestión de Tópicos

Este proyecto es una aplicación RESTful construida con **Spring Boot** que permite gestionar tópicos y usuarios en una plataforma. Los usuarios pueden crear, consultar, actualizar y eliminar tópicos, mientras que los usuarios deben registrarse e iniciar sesión para poder interactuar con los tópicos.

## Funcionalidad

El servicio permite las siguientes operaciones relacionadas con los tópicos:

1. **Crear un nuevo tópico**: Los usuarios pueden crear un tópico proporcionando un título, mensaje y estado.
2. **Obtener todos los tópicos**: Los usuarios pueden consultar todos los tópicos disponibles.
3. **Obtener un tópico por ID**: Los usuarios pueden consultar un tópico específico por su ID.
4. **Actualizar un tópico**: Los usuarios pueden modificar los detalles de un tópico que han creado.
5. **Eliminar un tópico**: Los usuarios pueden eliminar un tópico que han creado.

El sistema también permite la gestión de usuarios, con opciones de registro e inicio de sesión utilizando autenticación basada en JWT.

## Uso

Al ejecutar el programa, el usuario puede interactuar con la API realizando las siguientes acciones:

1. **Registrar un usuario**: Al registrar un usuario, este podrá obtener un token JWT para autenticar sus futuras solicitudes.
2. **Iniciar sesión**: El usuario inicia sesión proporcionando su email y contraseña, y obtiene un token JWT para autenticar futuras peticiones.
3. **Interacción con los tópicos**: 
    - Los usuarios pueden crear, consultar, actualizar y eliminar tópicos, pero solo podrán modificar o eliminar aquellos que hayan creado previamente.

## Tecnologías utilizadas

- **Spring Boot**: Para la creación de la API RESTful.
- **Spring Security**: Para la autenticación y autorización con JWT.
- **JPA (Java Persistence API)**: Para la gestión de la base de datos.
- **Lombok**: Para la generación automática de código como getters, setters y constructores.

## Endpoints

### **Tópicos**

- **POST `/topico/crear`**: Crear un nuevo tópico.
    - Requiere autenticación (JWT).
    - Solicita un objeto JSON con los detalles del tópico.

- **GET `/topico/get`**: Obtener todos los tópicos.
    - Requiere autenticación (JWT).

- **GET `/topico/{id}`**: Obtener un tópico por ID.
    - Requiere autenticación (JWT).

- **PUT `/topico/actualizar`**: Actualizar un tópico existente.
    - Requiere autenticación (JWT).
    - Solicita un objeto JSON con los detalles actualizados del tópico.

- **DELETE `/topico/{id}`**: Eliminar un tópico por ID.
    - Requiere autenticación (JWT).

### **Usuarios**

- **POST `/registrar`**: Registrar un nuevo usuario.
    - Solicita un objeto JSON con los detalles del usuario (nombre, email y contraseña).

- **POST `/login`**: Iniciar sesión y obtener un token JWT.
    - Solicita un objeto JSON con email y contraseña del usuario.
