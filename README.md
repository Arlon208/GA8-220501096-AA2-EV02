# Sistema de Gestión para Veterinaria

## Descripción
Esta es una aplicación móvil para la gestión interna de una veterinaria. El objetivo principal es ofrecer una solución local y sencilla para el manejo de usuarios, clientes y futuras funciones como la gestión de mascotas y citas. La aplicación se está desarrollando en Android Studio utilizando Java y una base de datos local SQLite.

## Estado del Proyecto
Actualmente, el proyecto tiene implementados los siguientes módulos funcionales:

### 1. **Módulo de Autenticación (Login)**
- **Funcionalidad:** Permite a los usuarios iniciar sesión con credenciales almacenadas en una base de datos local SQLite.
- **Detalles técnicos:**
  - **Tecnología:** Java, SQLite.
  - **Validación:** Se verifica el usuario y la contraseña contra la tabla `usuarios` en la base de datos `veterinaria.db`.
  - **Credenciales por defecto:** `usuario: arlon`, `contraseña: admin`.

### 2. **Menú Principal**
- **Funcionalidad:** Pantalla de menú que se muestra después de un inicio de sesión exitoso. Proporciona acceso a los diferentes módulos del sistema.
- **Detalles técnicos:**
  - **Diseño:** Interfaz de usuario con botones de menú para `Clientes`, `Mascotas` y `Citas`.
  - **Navegación:** Al hacer clic en el botón de Clientes, se navega al siguiente menú.

### 3. **Menú de Clientes**
- **Funcionalidad:** Sub-menú dedicado a la gestión de clientes. Contiene opciones para registrar y buscar clientes.
- **Detalles técnicos:**
  - **Navegación:** Permite volver al menú principal.
  - **Opciones:** Botones para "Registrar Cliente" y "Buscar Cliente".

### 4. **Registro de Clientes**
- **Funcionalidad:** Permite a los usuarios ingresar los datos de un nuevo cliente (cédula, nombre, teléfono, ciudad y dirección) y guardarlos en la base de datos local.
- **Detalles técnicos:**
  - **Persistencia de datos:** Los datos se guardan en la tabla `clientes` de la base de datos SQLite.
  - **Interfaz:** Formulario con campos de texto y botones de "Guardar" y "Cancelar". El diseño es deslizable (`ScrollView`) para adaptarse a diferentes tamaños de pantalla.

### 5. **Búsqueda de Clientes**
- **Funcionalidad:** Módulo para buscar la información de un cliente por su número de cédula.
- **Detalles técnicos:**
  - **Consulta:** Realiza una consulta a la base de datos SQLite para encontrar el cliente.
  - **Visualización:** Muestra la información del cliente en la pantalla si es encontrado, o un mensaje si no existe.

## Requisitos
- **Android Studio** (versión 2023.1 o superior).
- Un dispositivo o emulador con **Android 5.0 (Lollipop)** o superior.

## Cómo Ejecutar el Proyecto
1. Clona o descarga este repositorio.
2. Abre el proyecto en Android Studio.
3. Conecta un dispositivo Android o inicia un emulador.
4. Ejecuta el proyecto desde Android Studio.
5. **Importante:** Si realizas cambios en la estructura de la base de datos (por ejemplo, añadiendo tablas), debes desinstalar la aplicación del dispositivo/emulador para que los cambios se apliquen en la próxima ejecución.

## Próximos Pasos (Pendientes)
- [ ] Implementar la funcionalidad de `Mascotas`.
- [ ] Implementar la funcionalidad de `Citas`.
- [ ] Añadir validaciones de entrada más robustas en los formularios.
