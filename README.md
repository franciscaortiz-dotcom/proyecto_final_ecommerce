E-commerce Insumos Médicos

Este es el proyecto de E-commerce de insumos médicos siendo la versión final del proyecto integrando lo construido en módulos previos. La aplicación permite la gestión de un catálogo de insumos médicos, carrito de compras y autenticación de usuarios.

Enlace al repositorio GitHub
https://github.com/franciscaortiz-dotcom/proyecto_final_ecommerce.git

Requisitos para la ejecución 
Para ejecutar este proyecto debes de tener instalado:
•	PostgreSQL/pgAdmin.
•	Maven.
•	Eclipse 

Configuración (application.properties)
Configura tus credenciales de base de datos en src/main/resources/application.properties:
spring.datasource.url=jdbc:mysql:// http://localhost:5432/ecommerce_admin
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update

Iniciar la aplicación
1.	Clona este repositorio en tu equipo.
2.	Crea la base de datos en PostgreSQL con el nombre que configuraste en application.properties.
3.	Importa el proyecto en tu IDE como un proyecto Maven existente.
4.	Abre tu navegador y accede a: http://localhost:8080

Roles y Rutas Principales
 		
Rol: Visitante	Rutas permitidas:  login, /registro, /catalogo	Descripción: Puede ver el catálogo de productos, pero no el carrito.
Rol: Usuario	Rutas permitidas:  login,/carrito, /catalogo	Descripción: Puede agregar al carrito y gestionar sus compras.
Rol: Administrador	Rutas permitidas:  admin, /catalogo, /carrito	Descripción: Gestión total: ver/editar productos y ver el sistema completo.

Credenciales de prueba
Rol Admin	Correo: franciscaortiz@gmail.com	Contraseña: fran123
Rol Cliente	Correo: milkaortiz@gmail.com	Contraseña: milka123