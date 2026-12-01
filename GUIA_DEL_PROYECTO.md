# Guía del Aplicativo Inversiones Valderrama

Esta guía explica cómo ejecutar y usar el aplicativo, qué hace cada pantalla y cómo se conecta con la API y PostgreSQL.

## 1. Cómo funciona el sistema

El sistema tiene tres partes:

1. **Interfaz web (`frontend/`)**: las pantallas que ves en el navegador. Envía solicitudes HTTP a la API; nunca se conecta directamente a PostgreSQL.
2. **Backend (Java y Spring Boot, `src/main/java/`)**: recibe esas solicitudes, valida reglas del negocio y ejecuta consultas SQL mediante los repositorios.
3. **Base de datos (PostgreSQL, scripts `sql/`)**: conserva el catálogo, inventario, compras, precios y movimientos.

El recorrido típico es: llenas un formulario → el navegador llama un endpoint REST → el backend valida los datos → PostgreSQL guarda los cambios → la API devuelve un resultado o un error → la interfaz lo muestra.

## 2. Iniciar y detener el aplicativo

Requisitos: Java JDK 17 o posterior y PostgreSQL iniciado. La base configurada por defecto se llama `proyecto_final`; la URL, el usuario y la contraseña están en `src/main/resources/application.properties`.

Desde PowerShell, en la carpeta del proyecto, inicia el backend:

```powershell
.\mvnw.cmd spring-boot:run
```

Cuando aparezca el mensaje `Started AplicativoInversionesValderramaSasApplication`, abre [http://localhost:8080/](http://localhost:8080/). Mantén abierta la ventana de PowerShell mientras lo usas. Para detenerlo, vuelve a esa ventana y pulsa **Ctrl+C**.

Si la aplicación no muestra los datos, comprueba que PostgreSQL esté iniciado, que exista `proyecto_final`, que hayas ejecutado los tres scripts en orden y que las credenciales de `application.properties` coincidan con las de tu PostgreSQL.

## 3. Navegación del front

La barra lateral se adapta a pantallas pequeñas. Selecciona el módulo que quieras abrir:

| Pantalla | Para qué sirve |
|---|---|
| **Resumen** | Muestra conteos del catálogo, saldos registrados y movimientos del día; también ofrece accesos rápidos. |
| **Inventario** | Lista los repuestos con sus identificadores, subcategorías, marcas y límites de stock. |
| **Movimientos** | Registra una entrada o salida de un lote en una ubicación. |
| **Traslados** | Mueve existencias de un lote entre dos ubicaciones. |
| **Compras** | Registra una compra, crea el lote recibido y suma sus unidades a una ubicación. |
| **Precios** | Actualiza el precio publicado de un lote y guarda la auditoría del cambio. |
| **Cierre diario** | Archiva los movimientos actuales y deja vacía la lista del día. |
| **Reportes** | Consulta vistas e informes de catálogo, inventario, movimientos, proveedores y precios. |
| **Administración** | Crea, consulta, edita y elimina repuestos, categorías, clientes, proveedores y ubicaciones. |

La interfaz presenta el logo de la empresa. Los formularios y consultas usan la API REST del mismo backend.

## 4. Cómo usar cada formulario R5

Los IDs deben existir en la base. Para conocerlos, revisa **Inventario**, los reportes, o las tablas correspondientes desde pgAdmin. Los números de ejemplo de esta guía provienen de `sql/02_seed_data.sql`; si ya hiciste pruebas, las existencias actuales pueden ser diferentes.

### Registrar movimiento

Endpoint: `POST /movimientos`.

- Elige **Salida / venta** o **Entrada / recepción**.
- Indica lote, ubicación, cantidad y responsable.
- Una salida requiere **ID cliente**. Una entrada requiere **ID proveedor**.
- El precio sin IVA es opcional; si se deja vacío, el backend usa el costo del lote.
- La fecha y la hora las asigna el servidor.

Al guardar, se crea un registro en `movimiento_dia` y se actualiza `saldo_lote_ubicacion`. Una salida con stock insuficiente devuelve un error y no debe descontar unidades.

### Trasladar inventario

Endpoint: `POST /traslados`.

- Indica el lote, ubicación de origen, ubicación de destino, cantidad y responsable.
- El origen y destino deben ser distintos.
- El lote y la ubicación de destino deben existir; el origen debe tener saldo suficiente.

El backend resta del saldo de origen, suma o crea el saldo del destino y crea dos movimientos: `TRASLADO_SALIDA` y `TRASLADO_ENTRADA`. Los cambios ocurren en una transacción: si falla una parte, se revierte todo.

Prueba de ejemplo con los datos iniciales: lote `1`, origen `1`, destino `2`, cantidad `1`. Revisa **Reportes → Inventario por ubicación** para comparar saldos y **Reportes → Movimientos del día** para ver las dos partes. Si ya usaste esos datos, verifica antes el saldo actual.

### Registrar compra e ingreso

Endpoint: `POST /compras/ingreso-lote`.

- Indica proveedor, fecha de compra, repuesto, cantidad recibida, costos unitarios, si el IVA está incluido y ubicación de ingreso.
- Número de factura, valores totales y observación pueden completarse cuando correspondan.

La operación crea filas en `compra` y `lote`, y aumenta o crea el saldo en `saldo_lote_ubicacion`. Si cualquiera de los IDs relacionados no existe, la API devuelve un error.

### Actualizar precio

Endpoint: `PUT /precios/lotes/{idLote}`.

- Indica el lote, nuevo precio publicado y responsable.
- La observación es opcional.

Se actualiza `precio_manual` y se inserta el cambio en `historial_precio`. Comprueba el resultado en **Reportes → Precios por lote** y consulta el historial desde pgAdmin.

### Cierre diario

Endpoint: `POST /cierres-diarios`.

- Indica el responsable; observación y nombres de archivos son opcionales.
- Si omites los nombres de Excel y PDF, el backend los genera con la fecha.

El cierre crea el registro en `cierre_diario`, mueve todas las filas de `movimiento_dia` a `movimiento_historico` y deja vacía la tabla diaria. **Haz esta prueba al final**: modifica deliberadamente los datos de operación y no es un simple botón para consultar.

## 5. Administración (CRUD)

CRUD significa **crear, leer, actualizar y eliminar** registros. En **Administración**, escoge la entidad:

- **Repuestos**: requiere nombre, condición, subcategoría, marca, estado, unidad y stocks mínimo y máximo.
- **Categorías**: requiere nombre.
- **Clientes**: razón social; los demás datos de contacto son opcionales.
- **Proveedores**: razón social; los demás datos comerciales y de contacto son opcionales.
- **Ubicaciones**: piso, zona, estante y nivel.

Pulsa **Nuevo registro** para crear, **Editar** para cargar y modificar uno existente, y **Eliminar** para borrarlo después de confirmar. Las relaciones de la base protegen los datos: por ejemplo, una categoría o ubicación usada por otros registros puede no poder eliminarse. En ese caso, la interfaz muestra el error enviado por la API.

El proyecto no incluye cuentas de usuario, pantalla de login ni permisos por rol. El CRUD disponible administra datos del negocio, no usuarios del sistema.

## 6. Reportes disponibles

Entra a **Reportes** y elige una consulta:

| Reporte | Endpoint |
|---|---|
| Catálogo de repuestos | `GET /reportes/catalogo-repuestos` |
| Inventario por ubicación | `GET /reportes/inventario-ubicaciones` |
| Movimientos del día | `GET /reportes/movimientos-dia` |
| Precios por lote | `GET /reportes/precios-lotes` |
| Proveedores con compras | `GET /reportes/proveedores-con-compras` |
| Movimientos por lote | `GET /reportes/movimientos-por-lote` |
| Comparativa de precios promedio | `GET /reportes/comparativa-precios-promedio` |

Después de guardar una operación, vuelve a cargar el reporte correspondiente para verificar el dato actualizado.

## 7. Comprobar que un formulario funcionó

1. Confirma que el formulario muestre un aviso de éxito.
2. Abre el reporte relacionado y consulta los saldos, movimientos o precios actualizados.
3. Si quieres verificar directamente en pgAdmin, conecta Query Tool a `proyecto_final` y consulta las tablas mencionadas en esta guía.
4. Para comprobar validaciones, prueba con una cantidad mayor al saldo de origen en un traslado o una salida. Debe aparecer un mensaje de error y el saldo debe conservarse.

La interfaz muestra los errores de validación y de reglas del negocio que devuelve el backend. Los errores de conexión a PostgreSQL también pueden aparecer en la consola de PowerShell donde corre Spring Boot.

## 8. Endpoints CRUD del backend

Además de R5, el backend ofrece CRUD REST para repuestos, categorías, clientes, proveedores y ubicaciones. Para cada recurso, `GET /recurso` lista, `GET /recurso/{id}` consulta uno, `POST /recurso` crea, `PUT /recurso/{id}` actualiza y `DELETE /recurso/{id}` elimina cuando las claves foráneas lo permiten. Los cuatro endpoints base son `/repuestos`, `/categorias`, `/clientes`, `/proveedores` y `/ubicaciones`.

La autenticación, gestión de usuarios y permisos por roles no están implementados actualmente.
