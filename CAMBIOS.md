# Cambios aplicados a los tres proyectos

## Comunes
- Spring Boot unificado en **3.5.0** (estable; se quitó el `3.3.12-SNAPSHOT` y el repositorio de snapshots).
- Se agregó `spring-boot-starter-validation` y validaciones en los modelos (`@NotBlank`, `@Email`, `@PositiveOrZero`, ...).
- Inyección por constructor (`@RequiredArgsConstructor` + campos `final`) en vez de `@Autowired` en campos.
- Listas en memoria con `CopyOnWriteArrayList` (seguras con peticiones concurrentes).
- Respuestas con códigos HTTP correctos: `201` al crear, `404` si no existe, `204` al eliminar, `409` si hay duplicados, `400` si los datos no son válidos.
- Un puerto por servicio para poder levantarlos juntos:

| Proyecto        | Puerto | Base                                  |
|-----------------|--------|---------------------------------------|
| apiMarket       | 8081   | `/api/v1/usuarios`                    |
| ApiEcomarket    | 8082   | `/api/v1/productos`                   |
| carritocompras  | 8083   | `/api/v1/productos`, `/api/v1/carrito` |

- Se agregó Maven Wrapper (`mvnw`), `.gitignore` y `application.properties` donde faltaban. Se quitó la carpeta `target/`.

## apiMarket (Usuarios)
- **RUT ahora es `String`** (admite dígito verificador "K"; ej. `12345678-K`).
- `actualizar()`: ya no sobrescribe al usuario de la posición 0 cuando el RUT no existe; ahora responde 404.
- `PUT /{rut}`: usa el RUT de la URL.
- `eliminar()`: se dejó una sola forma (la segunda "alternativa" tenía un error con la posición 0).
- POST rechaza RUT duplicado (409). Mensaje de eliminación corregido (ya no dice "Producto").
- Nuevo: `GET /api/v1/usuarios/nombre/{nombre}`.

## ApiEcomarket (Productos)
- Paquete renombrado a `com.ecomarket.productos` (minúsculas) y carpeta `services` → `service`.
- POST rechaza id o código duplicado (409); PUT responde 404 si no existe y 409 si el código lo usa otro producto.
- Nuevo: `GET /api/v1/productos/codigo/{codigo}`.

## carritocompras
- **Stock**: al agregar se valida que la cantidad sea > 0 y que haya stock suficiente (409 si no); el stock se descuenta al agregar y se devuelve al quitar o vaciar.
- `ItemCarrito` guarda una copia del producto (id, nombre, precio unitario) y muestra `subtotal`: cambiar o borrar el producto ya no altera el carrito.
- Nuevo: `DELETE /api/v1/carrito/{idProducto}` para quitar un solo producto.
- Precios en `int` (pesos chilenos) en vez de `double`.
- `GET /total` responde `{"total": 5970}`.

## Pendiente (no incluido)
- Que carritocompras consulte los productos a ApiEcomarket (`RestTemplate`/`WebClient`) en vez de tener su propio catálogo.
- Un carrito por usuario (hoy hay uno solo, compartido).
- Tests unitarios / de integración.
