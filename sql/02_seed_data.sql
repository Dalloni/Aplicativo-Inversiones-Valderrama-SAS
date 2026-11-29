-- ============================================================================
-- INSERCIÓN DE 5 FILAS DE PRUEBA POR TABLA
-- ============================================================================

-- 1. categoria (5 filas)
INSERT INTO categoria (nombre) VALUES
('Motor y Lubricación'),
('Sistema de Frenos'),
('Suspensión y Dirección'),
('Filtración'),
('Sistema Eléctrico');

-- 2. subcategoria (5 filas)
INSERT INTO subcategoria (id_categoria, nombre) VALUES
(1, 'Cárteres y Extensiones de Cárter'),
(2, 'Pastillas de Freno'),
(3, 'Amortiguadores'),
(4, 'Filtros de Aceite'),
(5, 'Alternadores y Arranques');

-- 3. marca (5 filas)
INSERT INTO marca (nombre) VALUES
('Bosch'),
('ACDelco'),
('Monroe'),
('Denso'),
('Valderrama OEM');

-- 4. estado (5 filas)
INSERT INTO estado (nombre) VALUES
('Activo'),
('Bajo Stock'),
('Agotado'),
('En Revisión'),
('Descontinuado');

-- 5. condicion (5 filas)
INSERT INTO condicion (nombre) VALUES
('Nuevo Original'),
('Nuevo Homologado'),
('Remanufacturado'),
('Exhibición'),
('Segunda Selección');

-- 6. unidad (5 filas)
INSERT INTO unidad (nombre) VALUES
('Unidad'),
('Juego x 4'),
('Par'),
('Kit'),
('Caja x 10');

-- 7. referencia_repuesto (5 filas)
INSERT INTO referencia_repuesto (tipo_referencia, codigo, estado_verificacion, observacion) VALUES
('OEM', 'GM-12640748', 'Verificado', 'Referencia original de fábrica para cárter'),
('Cruzada', 'BSH-0986494521', 'Verificado', 'Equivalente Bosch para pastillas delanteras'),
('OEM', 'MNR-37245', 'Verificado', 'Amortiguador delantero gas'),
('Cruzada', 'DNS-150-2010', 'Pendiente', 'Confirmar rosca con catálogo 2026'),
('Interna', 'IVN-ALT-90A', 'Verificado', 'Código interno de catálogo Valderrama');

-- 8. aplicacion_repuesto (5 filas)
INSERT INTO aplicacion_repuesto (tipo_motor, observacion, modelo_compatible) VALUES
('1.8L Gasolina 16V', 'Aplica modelos 2014 a 2020', 'Chevrolet Tracker'),
('2.5L Diésel Turbo', 'Cabina sencilla y doble', 'Toyota Hilux'),
('1.6L Gasolina', 'Versión mecánica y automática', 'Renault Duster'),
('2.0L Skyactiv', 'Sin modificaciones en soporte', 'Mazda CX-5'),
('1.4L Turbo', 'Aplica versión sedan y hatchback', 'Chevrolet Cruze');

-- 9. codigo_origen (5 filas)
INSERT INTO codigo_origen (sku_original, observacion) VALUES
('SKU-USA-88410', 'Importado lote Miami'),
('SKU-BRA-55201', 'Fabricación planta Brasil'),
('SKU-JPN-77412', 'Origen Japón'),
('SKU-KOR-33109', 'Origen Corea del Sur'),
('SKU-COL-10045', 'Ensamble nacional');

-- 10. parametro_sistema (5 filas)
INSERT INTO parametro_sistema (nombre, descripcion, valor) VALUES
('IVA_GENERAL', 'Porcentaje de IVA vigente en Colombia', '19'),
('MARGEN_MINIMO_DEFAULT', 'Margen mínimo sugerido para venta al público (%)', '25'),
('ALERTA_STOCK_DIAS', 'Días de cobertura mínima antes de alerta', '15'),
('MONEDA_BASE', 'Moneda principal de operación', 'COP'),
('HORA_CIERRE_DIARIO', 'Hora límite para ejecutar cierre de movimientos', '18:00');

-- 11. proveedor (5 filas)
INSERT INTO proveedor (contacto, razon_social, email, direccion, ciudad, nit, que_vende, telefono, especialidad) VALUES
('Carlos Méndez', 'Importadora Automotriz Andina SAS', 'ventas@andinaautopartes.co', 'Calle 13 # 34-50', 'Bogotá', '900451230-1', 'Partes de motor y cárteres', '6013456789', 'Motor'),
('Laura Gómez', 'Frenos y Fricción del Norte Ltda', 'lgomez@frenosnorte.com', 'Av. 30 de Agosto # 42-10', 'Pereira', '890123456-4', 'Pastillas, discos y bandas', '6063214567', 'Frenos'),
('Andrés Peña', 'Distribuidora Nacional de Suspensión SA', 'apena@dnsuspension.co', 'Cra. 50 # 25-80', 'Medellín', '900789123-7', 'Amortiguadores y terminales', '6044448899', 'Suspensión'),
('Marta Ruiz', 'Filtros y Lubricantes Colombia SAS', 'pedidos@filtroscol.com', 'Calle 80 # 68-22', 'Bogotá', '901234567-2', 'Filtros de aceite, aire y combustible', '3104567890', 'Filtración'),
('Jorge Castro', 'ElectroPartes del Valle SAS', 'jcastro@electrovalle.co', 'Autopista Sur # 23-15', 'Cali', '900654321-9', 'Alternadores, arranques y sensores', '6025551234', 'Eléctrico');

-- 12. ubicacion (5 filas)
INSERT INTO ubicacion (piso, zona, estante, nivel) VALUES
('Piso 1', 'Zona A - Motor', 'E-01', 'Nivel 1'),
('Piso 1', 'Zona B - Frenos', 'E-04', 'Nivel 2'),
('Piso 2', 'Zona C - Suspensión', 'E-02', 'Nivel 1'),
('Piso 1', 'Zona A - Filtración', 'E-06', 'Nivel 3'),
('Piso 2', 'Zona D - Eléctrico', 'E-03', 'Nivel 2');

-- 13. cliente (5 filas)
INSERT INTO cliente (razon_social, contacto, especialidad, email, direccion, ciudad, nit, que_se_vende, telefono) VALUES
('Taller Mecánico El Pistón SAS', 'Héctor Ramírez', 'Mecánica General', 'compras@elpiston.co', 'Cra. 24 # 63-18', 'Bogotá', '900321654-8', 'Repuestos de motor y filtros', '3112345678'),
('Serviteca La 80 Ltda', 'Sandra Morales', 'Frenos y Suspensión', 'smorales@serviteca80.com', 'Calle 80 # 70-12', 'Bogotá', '830456789-1', 'Pastillas de freno y amortiguadores', '3129876543'),
('Flota Transportes Rápidos SA', 'Diego Ortiz', 'Transporte de Carga', 'mantenimiento@rapidos.co', 'Km 3 Vía Siberia', 'Cota', '860111222-3', 'Filtros, alternadores y mantenimiento preventivo', '3156789012'),
('AutoServicios Del Sur SAS', 'Patricia Vargas', 'Multimarca', 'pvargas@autosur.co', 'Av. Boyacá # 15-40', 'Bogotá', '901987654-5', 'Repuestos generales', '3203456789'),
('Repuestos y Taller El Maestro', 'Luis Fernando Gil', 'Rectificadora', 'elmaestro@taller.co', 'Calle 17 # 28-33', 'Soacha', '79654321-0', 'Cárteres, empaques y partes de motor', '3145678901');

-- 14. cierre_diario (5 filas)
INSERT INTO cierre_diario (archivo_excel, observacion, fecha_hora_cierre, responsable, archivo_pdf) VALUES
('cierre_2026_11_23.xlsx', 'Cierre sin novedades', '2026-11-23 18:05:00', 'Rene Santiago Rodríguez', 'cierre_2026_11_23.pdf'),
('cierre_2026_11_24.xlsx', 'Ajuste menor verificado en bodega', '2026-11-24 18:10:00', 'Stefany Daniela Morales', 'cierre_2026_11_24.pdf'),
('cierre_2026_11_25.xlsx', 'Cierre normal día miércoles', '2026-11-25 18:02:00', 'David Alejandro Lozano', 'cierre_2026_11_25.pdf'),
('cierre_2026_11_26.xlsx', 'Ingreso de importación motor', '2026-11-26 18:15:00', 'Rene Santiago Rodríguez', 'cierre_2026_11_26.pdf'),
('cierre_2026_11_27.xlsx', 'Cierre previo fin de semana', '2026-11-27 18:00:00', 'Stefany Daniela Morales', 'cierre_2026_11_27.pdf');

-- 15. repuesto (5 filas)
INSERT INTO repuesto (id_condicion, id_subcategoria, id_marca, id_estado, id_unidad, nombre, stock_minimo, stock_maximo) VALUES
(1, 1, 5, 1, 1, 'Extensión de Cárter Aluminio Reforzado 1.8L', 3, 20),
(1, 2, 1, 1, 2, 'Juego Pastillas de Freno Delanteras Cerámica', 10, 60),
(2, 3, 3, 1, 3, 'Amortiguador Delantero Hidráulico Heavy Duty', 4, 30),
(1, 4, 4, 1, 1, 'Filtro de Aceite Blindado Rosca 3/4', 15, 100),
(3, 5, 2, 2, 1, 'Alternador 12V 90A Polea Libre', 2, 12);

-- 16. extension_carter (5 filas - subtipo 1:1 de repuesto; usamos los 5 repuestos para cumplir 5 filas de prueba)
INSERT INTO extension_carter (id_repuesto, posicion_sumidero, capacidad_galones) VALUES
(1, 'Trasero', 1.75),
(2, 'Delantero', 1.50),
(3, 'Central', 2.00),
(4, 'Lateral Derecho', 1.25),
(5, 'Trasero Profundo', 2.25);

-- 17. repuesto_referencia (5 filas)
INSERT INTO repuesto_referencia (id_repuesto, id_referencia) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5);

-- 18. repuesto_aplicacion (5 filas)
INSERT INTO repuesto_aplicacion (id_repuesto, id_aplicacion) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5);

-- 19. repuesto_codigo_origen (5 filas)
INSERT INTO repuesto_codigo_origen (id_repuesto, id_codigo_origen) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5);

-- 20. compra (5 filas)
INSERT INTO compra (id_proveedor, total, numero_factura, fecha_compra, subtotal, descuento, impuestos, observacion) VALUES
(1, 2380000.00, 'FAC-10452', '2026-11-10', 2000000.00, 0.00, 380000.00, 'Compra inicial lote cárteres'),
(2, 3570000.00, 'FAC-88910', '2026-11-12', 3000000.00, 0.00, 570000.00, 'Reposición línea de frenos'),
(3, 4760000.00, 'FAC-33219', '2026-11-15', 4000000.00, 0.00, 760000.00, 'Pedido mensual suspensión'),
(4, 1428000.00, 'FAC-55012', '2026-11-18', 1200000.00, 0.00, 228000.00, 'Filtros de alta rotación'),
(5, 2975000.00, 'FAC-77401', '2026-11-20', 2500000.00, 0.00, 475000.00, 'Alternadores remanufacturados con garantía');

-- 21. lote (5 filas)
INSERT INTO lote (id_repuesto, id_compra, cantidad_recibida, costo_unitario_sin_iva, costo_unitario_factura, iva_incluido) VALUES
(1, 1, 10, 200000.00, 238000.00, TRUE),
(2, 2, 30, 100000.00, 119000.00, TRUE),
(3, 3, 20, 200000.00, 238000.00, TRUE),
(4, 4, 60, 20000.00, 23800.00, TRUE),
(5, 5, 5, 500000.00, 595000.00, TRUE);

-- 22. saldo_lote_ubicacion (5 filas)
INSERT INTO saldo_lote_ubicacion (id_lote, id_ubicacion, cantidad_actual) VALUES
(1, 1, 8),
(2, 2, 25),
(3, 3, 18),
(4, 4, 50),
(5, 5, 4);

-- 23. precio_manual (5 filas)
INSERT INTO precio_manual (id_lote, utilidad_porcentaje, precio_mercado, precio_publicado_manual, precio_minimo_manual, iva_incluido, observaciones) VALUES
(1, 35.00, 285000.00, 270000.00, 250000.00, FALSE, 'Precio competitivo frente a importadores directos'),
(2, 40.00, 150000.00, 140000.00, 130000.00, FALSE, 'Margen estándar línea frenos'),
(3, 30.00, 275000.00, 260000.00, 245000.00, FALSE, 'Descuento por par disponible'),
(4, 50.00, 34000.00, 30000.00, 27000.00, FALSE, 'Producto gancho para talleres'),
(5, 28.00, 680000.00, 640000.00, 600000.00, FALSE, 'Precio especial flota');

-- 24. historial_precio (5 filas)
INSERT INTO historial_precio (id_precio, fecha, precio_anterior, precio_nuevo, responsable, observacion) VALUES
(1, '2026-11-11', 260000.00, 270000.00, 'Rene Santiago Rodríguez', 'Ajuste por tasa de cambio'),
(2, '2026-11-13', 135000.00, 140000.00, 'Stefany Daniela Morales', 'Actualización lista proveedor'),
(3, '2026-11-16', 255000.00, 260000.00, 'David Alejandro Lozano', 'Revisión margen trimestral'),
(4, '2026-11-19', 28000.00, 30000.00, 'Rene Santiago Rodríguez', 'Nivelación con precio de mercado'),
(5, '2026-11-21', 620000.00, 640000.00, 'Stefany Daniela Morales', 'Incremento costo transporte');

-- 25. movimiento_dia (5 filas - usa seq_movimiento_id automáticamente: IDs 1 a 5)
INSERT INTO movimiento_dia (id_cliente, id_proveedor, id_lote, id_ubicacion, costo_unitario_momento_sin_iva, fecha, hora, nombre_producto_snapshot, responsable, precio_sin_iva, cantidad, tipo_movimiento, observacion) VALUES
(1, NULL, 1, 1, 200000.00, '2026-11-28', '09:15:00', 'Extensión de Cárter Aluminio Reforzado 1.8L', 'Rene Santiago Rodríguez', 270000.00, 2, 'SALIDA', 'Venta mostrador Taller El Pistón'),
(2, NULL, 2, 2, 100000.00, '2026-11-28', '10:05:00', 'Juego Pastillas de Freno Delanteras Cerámica', 'Stefany Daniela Morales', 140000.00, 5, 'SALIDA', 'Despacho Serviteca La 80'),
(NULL, 3, 3, 3, 200000.00, '2026-11-28', '11:20:00', 'Amortiguador Delantero Hidráulico Heavy Duty', 'David Alejandro Lozano', 200000.00, 4, 'ENTRADA', 'Reposición parcial bodega'),
(3, NULL, 4, 4, 20000.00, '2026-11-28', '14:10:00', 'Filtro de Aceite Blindado Rosca 3/4', 'Rene Santiago Rodríguez', 30000.00, 10, 'SALIDA', 'Pedido mantenimiento flota'),
(5, NULL, 5, 5, 500000.00, '2026-11-28', '15:45:00', 'Alternador 12V 90A Polea Libre', 'Stefany Daniela Morales', 640000.00, 1, 'SALIDA', 'Entrega urgente rectificadora');

-- 26. movimiento_historico (5 filas - usa seq_movimiento_id automáticamente: IDs 6 a 10)
INSERT INTO movimiento_historico (id_cierre, id_cliente, id_proveedor, id_lote, id_ubicacion, costo_unitario_momento_sin_iva, fecha, hora, nombre_producto_snapshot, responsable, precio_sin_iva, cantidad, tipo_movimiento, observacion) VALUES
(1, NULL, 1, 1, 1, 200000.00, '2026-11-23', '08:30:00', 'Extensión de Cárter Aluminio Reforzado 1.8L', 'Rene Santiago Rodríguez', 200000.00, 10, 'ENTRADA', 'Ingreso factura FAC-10452'),
(2, NULL, 2, 2, 2, 100000.00, '2026-11-24', '09:40:00', 'Juego Pastillas de Freno Delanteras Cerámica', 'Stefany Daniela Morales', 100000.00, 30, 'ENTRADA', 'Ingreso factura FAC-88910'),
(3, 4, NULL, 3, 3, 200000.00, '2026-11-25', '11:15:00', 'Amortiguador Delantero Hidráulico Heavy Duty', 'David Alejandro Lozano', 260000.00, 2, 'SALIDA', 'Venta AutoServicios Del Sur'),
(4, 1, NULL, 4, 4, 20000.00, '2026-11-26', '16:00:00', 'Filtro de Aceite Blindado Rosca 3/4', 'Rene Santiago Rodríguez', 30000.00, 12, 'SALIDA', 'Venta semanal taller'),
(5, NULL, 5, 5, 5, 500000.00, '2026-11-27', '10:50:00', 'Alternador 12V 90A Polea Libre', 'Stefany Daniela Morales', 500000.00, 5, 'ENTRADA', 'Ingreso factura FAC-77401');
