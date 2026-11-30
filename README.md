# Aplicativo Inversiones Valderrama S.A.S.

Aplicación para administrar repuestos, compras, existencias, precios y movimientos de inventario de una empresa que comercializa refacciones para transporte pesado y maquinaria. Expone una API REST conectada a PostgreSQL y una interfaz web sencilla para consultar repuestos y registrar movimientos. Las operaciones de inventario se validan y ejecutan con transacciones para conservar la consistencia de los datos.

## Integrantes

- Rene Santiago Rodríguez - 20232020223
- Stefany Daniela Morales Márquez - 20242020238
- David Alejandro Lozano Nieto - 20241020032

## Requisitos previos

- Java JDK 17 o posterior.
- PostgreSQL 15 o posterior y pgAdmin (opcional, recomendado para ejecutar los scripts).
- Git para clonar el repositorio.
- Puerto `5432` disponible para PostgreSQL y puerto `8080` disponible para la aplicación.

## Instalación y ejecución

1. Clona el repositorio y entra en la carpeta:

   ```powershell
   git clone https://github.com/Dalloni/Aplicativo-Inversiones-Valderrama-SAS.git
   cd Aplicativo-Inversiones-Valderrama-SAS
   ```

2. En PostgreSQL crea una base de datos llamada `proyecto_final`.

3. En pgAdmin abre Query Tool conectado a `proyecto_final` y ejecuta, en este orden, los archivos del directorio `sql/`:

   1. `sql/01_schema.sql` — crea tablas, secuencias, claves y restricciones.
   2. `sql/02_seed_data.sql` — carga datos de ejemplo.
   3. `sql/03_views.sql` — crea vistas para los reportes.

4. Revisa `src/main/resources/application.properties`. La configuración predeterminada es:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/proyecto_final
   spring.datasource.username=postgres
   spring.datasource.password=postgres
   ```

   Cambia usuario o contraseña si son diferentes en tu instalación local. No subas credenciales personales al repositorio.

5. Desde la raíz del proyecto inicia la aplicación:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

6. Abre [http://localhost:8080/](http://localhost:8080/) para usar la interfaz. La lista consulta `GET /repuestos`; el formulario registra movimientos en `POST /movimientos`.

## Diagrama entidad-relación

El diagrama muestra las relaciones principales del catálogo, compras, inventario, precios y movimientos.

```mermaid
erDiagram
    CATEGORIA ||--o{ SUBCATEGORIA : contiene
    SUBCATEGORIA ||--o{ REPUESTO : clasifica
    MARCA ||--o{ REPUESTO : identifica
    CONDICION ||--o{ REPUESTO : describe
    ESTADO ||--o{ REPUESTO : indica
    UNIDAD ||--o{ REPUESTO : mide
    PROVEEDOR ||--o{ COMPRA : suministra
    COMPRA ||--o{ LOTE : incluye
    REPUESTO ||--o{ LOTE : se_recibe_en
    LOTE ||--o{ SALDO_LOTE_UBICACION : mantiene
    UBICACION ||--o{ SALDO_LOTE_UBICACION : almacena
    LOTE ||--o| PRECIO_MANUAL : tiene
    PRECIO_MANUAL ||--o{ HISTORIAL_PRECIO : registra
    CLIENTE ||--o{ MOVIMIENTO_DIA : compra
    PROVEEDOR ||--o{ MOVIMIENTO_DIA : abastece
    LOTE ||--o{ MOVIMIENTO_DIA : afecta
    UBICACION ||--o{ MOVIMIENTO_DIA : ocurre_en
    CIERRE_DIARIO ||--o{ MOVIMIENTO_HISTORICO : archiva
    CLIENTE ||--o{ MOVIMIENTO_HISTORICO : compra
    PROVEEDOR ||--o{ MOVIMIENTO_HISTORICO : abastece
    LOTE ||--o{ MOVIMIENTO_HISTORICO : afecta
    UBICACION ||--o{ MOVIMIENTO_HISTORICO : ocurre_en

    CATEGORIA {
        int id_categoria PK
        string nombre
    }
    SUBCATEGORIA {
        int id_subcategoria PK
        int id_categoria FK
        string nombre
    }
    REPUESTO {
        int id_repuesto PK
        int id_subcategoria FK
        int id_marca FK
        int id_condicion FK
        int id_estado FK
        int id_unidad FK
        string nombre
        int stock_minimo
        int stock_maximo
    }
    PROVEEDOR {
        int id_proveedor PK
        string razon_social
    }
    COMPRA {
        int id_compra PK
        int id_proveedor FK
        date fecha_compra
        decimal total
    }
    LOTE {
        int id_lote PK
        int id_repuesto FK
        int id_compra FK
        int cantidad_recibida
    }
    UBICACION {
        int id_ubicacion PK
        string zona
        string estante
    }
    SALDO_LOTE_UBICACION {
        int id_lote PK, FK
        int id_ubicacion PK, FK
        int cantidad_actual
    }
    PRECIO_MANUAL {
        int id_precio PK
        int id_lote FK
        decimal precio_publicado_manual
    }
    HISTORIAL_PRECIO {
        int id_historial PK
        int id_precio FK
        decimal precio_anterior
        decimal precio_nuevo
    }
    CLIENTE {
        int id_cliente PK
        string razon_social
    }
    MOVIMIENTO_DIA {
        int id_movimiento PK
        int id_lote FK
        int id_ubicacion FK
        int cantidad
        string tipo_movimiento
    }
    CIERRE_DIARIO {
        int id_cierre PK
        datetime fecha_hora_cierre
        string responsable
    }
    MOVIMIENTO_HISTORICO {
        int id_movimiento PK
        int id_cierre FK
        int id_lote FK
        int id_ubicacion FK
    }
```

## Endpoints

La API usa JSON. Las rutas de consulta usan `GET`; las operaciones que crean datos usan `POST`; actualizar un precio usa `PUT`.

| Método | Endpoint | Uso |
|---|---|---|
| `GET` | `/repuestos` | Lista repuestos. |
| `GET` | `/repuestos/{id}` | Consulta un repuesto. |
| `POST` | `/repuestos` | Crea un repuesto. |
| `PUT` | `/repuestos/{id}` | Actualiza un repuesto. |
| `DELETE` | `/repuestos/{id}` | Elimina un repuesto si las relaciones lo permiten. |
| `GET`, `POST`, `PUT`, `DELETE` | `/clientes`, `/proveedores`, `/categorias`, `/ubicaciones` | Operaciones CRUD de las entidades indicadas; consulta y creación usan la ruta base, actualización y eliminación usan `/{id}`. |
| `POST` | `/movimientos` | Registra una entrada o salida de inventario. |
| `POST` | `/traslados` | Traslada unidades de un lote entre ubicaciones. |
| `POST` | `/compras/ingreso-lote` | Registra compra, lote y recepción de unidades. |
| `PUT` | `/precios/lotes/{idLote}` | Actualiza el precio publicado y guarda su historial. |
| `POST` | `/cierres-diarios` | Cierra el día y archiva sus movimientos. |
| `GET` | `/reportes/catalogo-repuestos` | Catálogo con nombres de categoría, marca, condición y unidad. |
| `GET` | `/reportes/inventario-ubicaciones` | Existencias por lote y ubicación. |
| `GET` | `/reportes/movimientos-dia` | Detalle de los movimientos abiertos del día. |
| `GET` | `/reportes/precios-lotes` | Costos y precios manuales por lote. |
| `GET` | `/reportes/proveedores-con-compras` | Proveedores relacionados con compras. |
| `GET` | `/reportes/movimientos-por-lote` | Conteo y unidades movidas por lote. |
| `GET` | `/reportes/comparativa-precios-promedio` | Comparación del precio publicado con el promedio. |

## Cinco funcionalidades principales (R5)

| Funcionalidad | Qué hace | Endpoint | Tablas modificadas |
|---|---|---|---|
| Registrar movimiento | Registra entrada o salida; valida la contraparte y stock, y ajusta el saldo. | `POST /movimientos` | `movimiento_dia`, `saldo_lote_ubicacion` |
| Trasladar inventario | Resta unidades en el origen, las suma en el destino y registra las dos partes del traslado. | `POST /traslados` | `saldo_lote_ubicacion`, `movimiento_dia` |
| Registrar compra e ingreso | Guarda la compra, crea su lote y aumenta el saldo de la ubicación de recepción. | `POST /compras/ingreso-lote` | `compra`, `lote`, `saldo_lote_ubicacion` |
| Actualizar precio | Cambia el precio publicado del lote y conserva el anterior y el nuevo en el historial. | `PUT /precios/lotes/{idLote}` | `precio_manual`, `historial_precio` |
| Cierre diario | Crea el cierre, mueve los movimientos del día al histórico y deja vacío el registro diario. | `POST /cierres-diarios` | `cierre_diario`, `movimiento_dia`, `movimiento_historico` |

## Interfaz web

El código del front está separado en `frontend/`. Maven copia la interfaz y el logo al artefacto de Spring Boot como recursos estáticos (`/static`), por eso la interfaz y la API se sirven desde el mismo origen. El navegador solo consume endpoints REST; la conexión a PostgreSQL se mantiene dentro del backend.

La interfaz tiene navegación adaptable para el resumen, inventario, movimientos, traslados, compras, precios, cierre diario, reportes y administración. Permite registrar las cinco operaciones R5, consultar reportes, listar repuestos y hacer CRUD de repuestos, categorías, clientes, proveedores y ubicaciones. Si la API rechaza una operación —por stock insuficiente, validación u otra regla— el mensaje devuelto se muestra en pantalla.
