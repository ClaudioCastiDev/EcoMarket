EcoMarket

Conjunto de microservicios REST en Java y Spring Boot para una tienda en línea: gestión de usuarios, catálogo de productos y carrito de compras.

Proyecto académico grupal.

Servicios

Cada carpeta es un servicio independiente con su propio pom.xml. Se pueden levantar a la vez porque cada uno usa un puerto distinto.

Carpeta	Responsabilidad	Puerto	Ruta base
apiMarket	Usuarios	8081	/api/v1/usuarios
ApiEcomarket	Productos	8082	/api/v1/productos
carritocompras	Carrito de compras	8083	/api/v1/productos, /api/v1/carrito
Tecnologías
Área	Tecnología
Lenguaje	Java 17
Framework	Spring Boot 3.5.0
Validación	Bean Validation (@NotBlank, @Email, @PositiveOrZero)
Utilidades	Lombok
Build	Maven (con Maven Wrapper)
Persistencia	Listas en memoria (CopyOnWriteArrayList)
Arquitectura

Cada servicio sigue una estructura en capas:

controller → service → repository → model
Inyección de dependencias por constructor.
Validaciones en los modelos.
Códigos HTTP coherentes: 201 al crear, 204 al eliminar, 400 datos inválidos, 404 no encontrado, 409 duplicado o stock insuficiente.
Funcionalidades destacadas

Usuarios (apiMarket)

El RUT se maneja como String y admite dígito verificador "K" (ejemplo: 12345678-K).
Rechazo de RUT duplicado (409).
Búsqueda por nombre: GET /api/v1/usuarios/nombre/{nombre}.

Productos (ApiEcomarket)

Rechazo de id o código duplicado (409).
Búsqueda por código: GET /api/v1/productos/codigo/{codigo}.

Carrito (carritocompras)

Validación de cantidad (mayor a 0) y de stock disponible.
El stock se descuenta al agregar y se devuelve al quitar o vaciar el carrito.
Cada ítem guarda una copia del producto (id, nombre, precio unitario) y su subtotal.
Quitar un producto: DELETE /api/v1/carrito/{idProducto}.
Total del carrito: GET /api/v1/carrito/total, que responde {"total": 5970}.
Precios en pesos chilenos, como entero.
Cómo ejecutarlo

Requisitos: JDK 17. No necesitas instalar Maven.

Clona el repositorio:
bash
git clone https://github.com/ClaudioCastiDev/EcoMarket.git
cd EcoMarket
Levanta cada servicio en una terminal distinta:
bash
cd apiMarket
./mvnw spring-boot:run

En Windows usa mvnw.cmd spring-boot:run. Repite en ApiEcomarket y carritocompras.

Limitaciones conocidas
Los datos viven en memoria: se pierden al reiniciar cada servicio.
carritocompras tiene su propio catálogo y no consulta a ApiEcomarket.
Existe un único carrito compartido, no uno por usuario.
No hay pruebas unitarias ni de integración.

Los cambios aplicados al código están en CAMBIOS.md.

Mi contribución

Proyecto grupal en el que lideré el equipo y desarrollé la mayor parte del código de los tres servicios, además de los requerimientos, las historias de usuario y el plan de pruebas.

Autor

Claudio Castillo H.
