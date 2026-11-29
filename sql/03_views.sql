-- VISTA: vista_catalogo_repuestos
-- Combina repuesto con subcategoria, categoria, marca, condicion, estado y unidad.
-- Permite consultar el catálogo con nombres legibles y sus límites de stock mínimo y máximo.
-- Usada en el endpoint GET /reportes/catalogo-repuestos.
CREATE OR REPLACE VIEW vista_catalogo_repuestos AS
SELECT
    r.id_repuesto,
    r.nombre AS nombre_repuesto,
    c.id_categoria,
    c.nombre AS categoria,
    s.id_subcategoria,
    s.nombre AS subcategoria,
    m.id_marca,
    m.nombre AS marca,
    cd.id_condicion,
    cd.nombre AS condicion,
    e.id_estado,
    e.nombre AS estado,
    u.id_unidad,
    u.nombre AS unidad,
    r.stock_minimo,
    r.stock_maximo
FROM repuesto r
JOIN subcategoria s ON r.id_subcategoria = s.id_subcategoria
JOIN categoria c ON s.id_categoria = c.id_categoria
JOIN marca m ON r.id_marca = m.id_marca
JOIN condicion cd ON r.id_condicion = cd.id_condicion
JOIN estado e ON r.id_estado = e.id_estado
JOIN unidad u ON r.id_unidad = u.id_unidad;

-- VISTA: vista_inventario_ubicaciones
-- Combina saldo_lote_ubicacion, lote, repuesto y ubicacion.
-- Muestra la cantidad actual disponible por lote y ubicación física (piso, zona, estante, nivel).
-- Usada en el endpoint GET /reportes/inventario-ubicaciones.
CREATE OR REPLACE VIEW vista_inventario_ubicaciones AS
SELECT
    slu.id_saldo,
    r.id_repuesto,
    r.nombre AS nombre_repuesto,
    l.id_lote,
    l.id_compra,
    l.costo_unitario_sin_iva,
    l.costo_unitario_factura,
    l.iva_incluido,
    ub.id_ubicacion,
    ub.piso,
    ub.zona,
    ub.estante,
    ub.nivel,
    slu.cantidad_actual
FROM saldo_lote_ubicacion slu
JOIN lote l ON slu.id_lote = l.id_lote
JOIN repuesto r ON l.id_repuesto = r.id_repuesto
JOIN ubicacion ub ON slu.id_ubicacion = ub.id_ubicacion;

-- VISTA: vista_movimientos_dia_detalle
-- Combina movimiento_dia con lote, repuesto, ubicacion y (mediante LEFT JOIN) cliente y proveedor.
-- Permite auditar los movimientos activos del día con el producto, ubicación y contraparte asociada.
-- Usada en el endpoint GET /reportes/movimientos-dia.
CREATE OR REPLACE VIEW vista_movimientos_dia_detalle AS
SELECT
    md.id_movimiento,
    md.fecha,
    md.hora,
    md.tipo_movimiento,
    md.cantidad,
    md.precio_sin_iva,
    md.costo_unitario_momento_sin_iva,
    md.nombre_producto_snapshot,
    md.responsable,
    md.observacion,
    r.id_repuesto,
    r.nombre AS nombre_repuesto,
    l.id_lote,
    ub.id_ubicacion,
    ub.piso,
    ub.zona,
    ub.estante,
    ub.nivel,
    cl.id_cliente,
    cl.razon_social AS cliente_razon_social,
    pr.id_proveedor,
    pr.razon_social AS proveedor_razon_social
FROM movimiento_dia md
JOIN lote l ON md.id_lote = l.id_lote
JOIN repuesto r ON l.id_repuesto = r.id_repuesto
JOIN ubicacion ub ON md.id_ubicacion = ub.id_ubicacion
LEFT JOIN cliente cl ON md.id_cliente = cl.id_cliente
LEFT JOIN proveedor pr ON md.id_proveedor = pr.id_proveedor;

-- VISTA: vista_precios_lotes_repuesto
-- Combina precio_manual, lote, repuesto y marca.
-- Muestra el costo del lote, el porcentaje de utilidad y los precios de referencia/manuales por repuesto.
-- Usada en el endpoint GET /reportes/precios-lotes.
CREATE OR REPLACE VIEW vista_precios_lotes_repuesto AS
SELECT
    pm.id_precio,
    pm.id_lote,
    l.id_compra,
    r.id_repuesto,
    r.nombre AS nombre_repuesto,
    m.nombre AS marca,
    l.costo_unitario_sin_iva,
    l.costo_unitario_factura,
    pm.utilidad_porcentaje,
    pm.precio_mercado,
    pm.precio_publicado_manual,
    pm.precio_minimo_manual,
    pm.iva_incluido,
    pm.observaciones
FROM precio_manual pm
JOIN lote l ON pm.id_lote = l.id_lote
JOIN repuesto r ON l.id_repuesto = r.id_repuesto
JOIN marca m ON r.id_marca = m.id_marca;