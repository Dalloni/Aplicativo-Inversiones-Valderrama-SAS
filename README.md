# Aplicativo-Inversiones-Valderrama-SAS
Aplicativo de base de datos para una empresa que se dedica a la compra y venta de refacciones para grandes medios de transporte y maquinaria 

# Aplicativo Inversiones Valderrama Narváez SAS

## Descripción
El sistema de Inversiones Valderrama Narváez SAS es una aplicación backend en
Spring Boot con JdbcTemplate y base de datos relacional en PostgreSQL, diseñada para
gestionar el inventario, lotes, precios, movimientos y ubicaciones de repuestos automotrices y
refacciones para grandes medios de transporte y maquinaria. Resuelve el descontrol operativo
de llevar saldos por lote y ubicación física, cambios de precio sin trazabilidad y registros
manuales propensos a inconsistencias cuando ocurre un error a mitad de una operación.
Está dirigido al personal administrativo, de compras, de bodega/inventarios y de
ventas/facturación de la empresa. Sus funcionalidades principales incluyen la gestión CRUD
de entidades clave (repuesto, categoría, ubicacion, proveedor, cliente), consultas analíticas
mediante vistas SQL con JOIN y subconsultas, y cinco funcionalidades transaccionales (R5)
ejecutadas con @Transactional

## Integrantes
* *Rene Santiago Rodríguez Duarte - 20232020223*
* *Stefany Daniela Morales Márquez - 20242020238*
* *David Alejandro Lozano Nieto - 20241020032*

## Requisitos Previos
* **Java JDK:** 17 o superior
* **PostgreSQL:** 14 o superior (con pgAdmin 4 o `psql`)
* **Apache Maven:** 3.8+ (o el wrapper `./mvnw` incluido en el repositorio)
* **Navegador web moderno** (para acceder a la interfaz en `http://localhost:8080/`)

## Instalación y Ejecución
1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Dalloni/Aplicativo-Inversiones-Valderrama-SAS.git
   cd aplicativo_inversiones_valderrama_sas

   ejecutar los scripts de /sql/
   configurar la conexion en application.properties
   ejecutar

## Diagrama

* [Ver o descargar Diagrama ER (PDF)](Modelo_Relacional_Inventario_Valderrama_aplicando_reglas_v3.drawio.pdf)

## Endpunts

## Endpoints de la API

| Método | URL | Descripción |
| :--- | :--- | :--- |
| `GET` | `/repuestos` | Lista todos los repuestos registrados (`200 OK`) |
| `GET` | `/repuestos/{id}` | Consulta un repuesto por su ID (`200 OK` o `404 Not Found`) |
| `POST` | `/repuestos` | Crea un nuevo repuesto (`201 Created`) |
| `PUT` | `/repuestos/{id}` | Actualiza los datos de un repuesto existente (`200 OK` o `404 Not Found`) |
| `DELETE` | `/repuestos/{id}` | Elimina un repuesto por su ID (`204 No Content` o `404 Not Found`) |
| `GET` | `/categorias` | Lista todas las categorías (`200 OK`) |
| `GET` | `/categorias/{id}` | Consulta una categoría por su ID (`200 OK` o `404 Not Found`) |
| `POST` | `/categorias` | Crea una nueva categoría (`201 Created`) |
| `PUT` | `/categorias/{id}` | Actualiza una categoría existente (`200 OK` o `404 Not Found`) |
| `DELETE` | `/categorias/{id}` | Elimina una categoría por su ID (`204 No Content` o `404 Not Found`) |
| `GET` | `/ubicaciones` | Lista todas las ubicaciones de bodega (`200 OK`) |
| `GET` | `/ubicaciones/{id}` | Consulta una ubicación por su ID (`200 OK` o `404 Not Found`) |
| `POST` | `/ubicaciones` | Crea una nueva ubicación (`201 Created`) |
| `PUT` | `/ubicaciones/{id}` | Actualiza una ubicación existente (`200 OK` o `404 Not Found`) |
| `DELETE` | `/ubicaciones/{id}` | Elimina una ubicación por su ID (`204 No Content` o `404 Not Found`) |
| `GET` | `/proveedores` | Lista todos los proveedores (`200 OK`) |
| `GET` | `/proveedores/{id}` | Consulta un proveedor por su ID (`200 OK` o `404 Not Found`) |
| `POST` | `/proveedores` | Registra un nuevo proveedor (`201 Created`) |
| `PUT` | `/proveedores/{id}` | Actualiza un proveedor existente (`200 OK` o `404 Not Found`) |
| `DELETE` | `/proveedores/{id}` | Elimina un proveedor por su ID (`204 No Content` o `404 Not Found`) |
| `GET` | `/clientes` | Lista todos los clientes (`200 OK`) |
| `GET` | `/clientes/{id}` | Consulta un cliente por su ID (`200 OK` o `404 Not Found`) |
| `POST` | `/clientes` | Registra un nuevo cliente (`201 Created`) |
| `PUT` | `/clientes/{id}` | Actualiza un cliente existente (`200 OK` o `404 Not Found`) |
| `DELETE` | `/clientes/{id}` | Elimina un cliente por su ID (`204 No Content` o `404 Not Found`) |
| `GET` | `/reportes/catalogo-repuestos` | Consulta el catálogo de repuestos desde la vista SQL con `JOIN` (`R4`) |
| `GET` | `/reportes/inventario-ubicaciones` | Consulta el inventario por lote y ubicación desde la vista SQL con `JOIN` (`R4`) |
| `GET` | `/reportes/movimientos-dia` | Consulta los movimientos del día detallados desde la vista SQL con `JOIN` (`R4`) |
| `GET` | `/reportes/precios-lotes` | Consulta los precios y lotes desde la vista SQL con `JOIN` (`R4`) |
| `GET` | `/reportes/proveedores-con-compras` | Ejecuta subconsulta para listar proveedores que tienen compras registradas (`R3`) |
| `GET` | `/reportes/movimientos-por-lote` | Ejecuta subconsulta en `FROM` para consultar totales movidos por lote (`R3`) |
| `GET` | `/reportes/comparativa-precios-promedio` | Ejecuta subconsulta en `SELECT` para comparar precios publicados frente al promedio (`R3`) |
| `POST` | `/compras/ingreso-lote` | Registra compra, crea lote y crea/actualiza saldo en una sola transacción (`R5`) |
| `POST` | `/movimientos` | Registra movimiento diario (`ENTRADA` o `SALIDA`) validando contraparte y stock (`R5`) |
| `POST` | `/traslados` | Traslada stock entre dos ubicaciones y registra `TRASLADO_SALIDA` y `TRASLADO_ENTRADA` (`R5`) |
| `PUT` | `/precios/lotes/{idLote}` | Actualiza el precio publicado del lote y registra auditoría en `historial_precio` (`R5`) |
| `POST` | `/cierres-diarios` | Ejecuta el cierre diario y traslada `movimiento_dia` hacia `movimiento_historico` (`R5`) |


## Requerimientos Funcionales (R5)
Todas las operaciones transaccionales están anotadas con `@Transactional` en la capa de servicios para garantizar atomicidad y *rollback* automático si ocurre algún error a mitad de camino:

1. **Registro de movimiento diario (`POST /movimientos`)**
   * **Qué hace:** Valida que la contraparte corresponda al tipo de movimiento (`idProveedor` para `ENTRADA`, `idCliente` para `SALIDA`), verifica que exista el lote, bloquea el saldo de `(idLote, idUbicacion)`, valida stock disponible cuando es `SALIDA` (lanzando `StockInsuficienteException` si no alcanza), inserta el movimiento y actualiza el saldo.
   * **Tablas que consulta y modifica:** `lote`, `saldo_lote_ubicacion`, `movimiento_dia`.

2. **Ingreso de compra, creación de lote y saldo inicial (`POST /compras/ingreso-lote`)**
   * **Qué hace:** Registra la compra asociada al proveedor, crea el lote del repuesto con sus costos y registra o suma el saldo inicial en `saldo_lote_ubicacion` dentro de una sola transacción.
   * **Tablas que consulta y modifica:** `compra`, `lote`, `saldo_lote_ubicacion`.

3. **Traslado de lote entre ubicaciones (`POST /traslados`)**
   * **Qué hace:** Verifica que la ubicación de origen y la de destino sean distintas, comprueba la existencia del lote y de la ubicación destino, bloquea saldos, valida stock suficiente en origen, resta en origen, suma o crea el saldo en destino y registra `TRASLADO_SALIDA` y `TRASLADO_ENTRADA` en `movimiento_dia`.
   * **Tablas que consulta y modifica:** `lote`, `ubicacion`, `saldo_lote_ubicacion`, `movimiento_dia`.

4. **Actualización de precio publicado con auditoría (`PUT /precios/lotes/{idLote}`)**
   * **Qué hace:** Bloquea el registro de precio actual del lote, valida que el nuevo precio sea distinto al publicado vigente, actualiza el precio y guarda el registro de auditoría (`precio_anterior`, `precio_nuevo`, `responsable`, `fecha`) en la misma transacción.
   * **Tablas que consulta y modifica:** `precio_manual`, `historial_precio`.

5. **Ejecución de cierre diario (`POST /cierres-diarios`)**
   * **Qué hace:** Verifica que existan movimientos pendientes en `movimiento_dia`, crea el registro en `cierre_diario`, traslada los movimientos a `movimiento_historico` asociados al `id_cierre` y vacia `movimiento_dia` de forma atómica.
   * **Tablas que consulta y modifica:** `cierre_diario`, `movimiento_dia`, `movimiento_historico`.