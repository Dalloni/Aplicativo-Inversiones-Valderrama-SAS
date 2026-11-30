package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.CatalogoRepuestoDTO;
import com.aplicativo_inversiones_valderrama_sas.model.InventarioUbicacionDTO;
import com.aplicativo_inversiones_valderrama_sas.model.MovimientoDiaDetalleDTO;
import com.aplicativo_inversiones_valderrama_sas.model.PrecioLoteRepuestoDTO;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReporteRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReporteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<CatalogoRepuestoDTO> catalogoMapper = (rs, rowNum) -> {
        CatalogoRepuestoDTO dto = new CatalogoRepuestoDTO();
        dto.setIdRepuesto(rs.getInt("id_repuesto"));
        dto.setNombreRepuesto(rs.getString("nombre_repuesto"));
        dto.setIdCategoria(rs.getInt("id_categoria"));
        dto.setCategoria(rs.getString("categoria"));
        dto.setIdSubcategoria(rs.getInt("id_subcategoria"));
        dto.setSubcategoria(rs.getString("subcategoria"));
        dto.setIdMarca(rs.getInt("id_marca"));
        dto.setMarca(rs.getString("marca"));
        dto.setIdCondicion(rs.getInt("id_condicion"));
        dto.setCondicion(rs.getString("condicion"));
        dto.setIdEstado(rs.getInt("id_estado"));
        dto.setEstado(rs.getString("estado"));
        dto.setIdUnidad(rs.getInt("id_unidad"));
        dto.setUnidad(rs.getString("unidad"));
        dto.setStockMinimo(rs.getInt("stock_minimo"));
        dto.setStockMaximo(rs.getInt("stock_maximo"));
        return dto;
    };

    private final RowMapper<InventarioUbicacionDTO> inventarioMapper = (rs, rowNum) -> {
        InventarioUbicacionDTO dto = new InventarioUbicacionDTO();
        dto.setIdSaldo(rs.getInt("id_saldo"));
        dto.setIdRepuesto(rs.getInt("id_repuesto"));
        dto.setNombreRepuesto(rs.getString("nombre_repuesto"));
        dto.setIdLote(rs.getInt("id_lote"));
        dto.setIdCompra(rs.getObject("id_compra", Integer.class));
        dto.setCostoUnitarioSinIva(rs.getBigDecimal("costo_unitario_sin_iva"));
        dto.setCostoUnitarioFactura(rs.getBigDecimal("costo_unitario_factura"));
        dto.setIvaIncluido(rs.getBoolean("iva_incluido"));
        dto.setIdUbicacion(rs.getInt("id_ubicacion"));
        dto.setPiso(rs.getString("piso"));
        dto.setZona(rs.getString("zona"));
        dto.setEstante(rs.getString("estante"));
        dto.setNivel(rs.getString("nivel"));
        dto.setCantidadActual(rs.getInt("cantidad_actual"));
        return dto;
    };

    public List<CatalogoRepuestoDTO> obtenerCatalogoRepuestos() {
        String sql = "SELECT * FROM vista_catalogo_repuestos ORDER BY id_repuesto";
        return jdbcTemplate.query(sql, catalogoMapper);
    }

    public List<InventarioUbicacionDTO> obtenerInventarioUbicaciones() {
        String sql = "SELECT * FROM vista_inventario_ubicaciones ORDER BY id_saldo";
        return jdbcTemplate.query(sql, inventarioMapper);
    }

    private final RowMapper<MovimientoDiaDetalleDTO> movimientoDiaMapper = (rs, rowNum) -> {
    MovimientoDiaDetalleDTO dto = new MovimientoDiaDetalleDTO();
    dto.setIdMovimiento(rs.getInt("id_movimiento"));
    dto.setFecha(rs.getDate("fecha"));
    dto.setHora(rs.getTime("hora"));
    dto.setTipoMovimiento(rs.getString("tipo_movimiento"));
    dto.setCantidad(rs.getInt("cantidad"));
    dto.setPrecioSinIva(rs.getBigDecimal("precio_sin_iva"));
    dto.setCostoUnitarioMomentoSinIva(rs.getBigDecimal("costo_unitario_momento_sin_iva"));
    dto.setNombreProductoSnapshot(rs.getString("nombre_producto_snapshot"));
    dto.setResponsable(rs.getString("responsable"));
    dto.setObservacion(rs.getString("observacion"));
    dto.setIdRepuesto(rs.getInt("id_repuesto"));
    dto.setNombreRepuesto(rs.getString("nombre_repuesto"));
    dto.setIdLote(rs.getInt("id_lote"));
    dto.setIdUbicacion(rs.getInt("id_ubicacion"));
    dto.setPiso(rs.getString("piso"));
    dto.setZona(rs.getString("zona"));
    dto.setEstante(rs.getString("estante"));
    dto.setNivel(rs.getString("nivel"));
    dto.setIdCliente(rs.getObject("id_cliente", Integer.class));
    dto.setClienteRazonSocial(rs.getString("cliente_razon_social"));
    dto.setIdProveedor(rs.getObject("id_proveedor", Integer.class));
    dto.setProveedorRazonSocial(rs.getString("proveedor_razon_social"));
    return dto;
    };

    private final RowMapper<PrecioLoteRepuestoDTO> precioLoteMapper = (rs, rowNum) -> {
        PrecioLoteRepuestoDTO dto = new PrecioLoteRepuestoDTO();
        dto.setIdPrecio(rs.getInt("id_precio"));
        dto.setIdLote(rs.getInt("id_lote"));
        dto.setIdCompra(rs.getObject("id_compra", Integer.class));
        dto.setIdRepuesto(rs.getInt("id_repuesto"));
        dto.setNombreRepuesto(rs.getString("nombre_repuesto"));
        dto.setMarca(rs.getString("marca"));
        dto.setCostoUnitarioSinIva(rs.getBigDecimal("costo_unitario_sin_iva"));
        dto.setCostoUnitarioFactura(rs.getBigDecimal("costo_unitario_factura"));
        dto.setUtilidadPorcentaje(rs.getBigDecimal("utilidad_porcentaje"));
        dto.setPrecioMercado(rs.getBigDecimal("precio_mercado"));
        dto.setPrecioPublicadoManual(rs.getBigDecimal("precio_publicado_manual"));
        dto.setPrecioMinimoManual(rs.getBigDecimal("precio_minimo_manual"));
        dto.setIvaIncluido(rs.getBoolean("iva_incluido"));
        dto.setObservaciones(rs.getString("observaciones"));
        return dto;
    };

    public List<MovimientoDiaDetalleDTO> obtenerMovimientosDia() {
        String sql = "SELECT * FROM vista_movimientos_dia_detalle ORDER BY id_movimiento";
        return jdbcTemplate.query(sql, movimientoDiaMapper);
    }

    public List<PrecioLoteRepuestoDTO> obtenerPreciosLotes() {
        String sql = "SELECT * FROM vista_precios_lotes_repuesto ORDER BY id_precio";
        return jdbcTemplate.query(sql, precioLoteMapper);
    }

    public List<java.util.Map<String, Object>> obtenerProveedoresConCompras() {
        String sql = """
            -- SUBCONSULTA 3 (en WHERE con IN): Proveedores con compras registradas.
            SELECT
                p.id_proveedor,
                p.razon_social,
                p.nit,
                p.ciudad,
                p.telefono
            FROM proveedor p
            WHERE p.id_proveedor IN (
                SELECT DISTINCT id_proveedor
                FROM compra
            )
            ORDER BY p.razon_social
            """;
        return jdbcTemplate.queryForList(sql);
    }

    public List<java.util.Map<String, Object>> obtenerMovimientosPorLote() {
        String sql = """
            -- SUBCONSULTA 4 (en FROM): Total de movimientos y unidades por lote en movimiento_dia.
            SELECT
                r.id_repuesto,
                r.nombre AS nombre_repuesto,
                m_lote.id_lote,
                m_lote.total_movimientos,
                m_lote.total_unidades
            FROM (
                SELECT
                    id_lote,
                    COUNT(*) AS total_movimientos,
                    SUM(cantidad) AS total_unidades
                FROM movimiento_dia
                GROUP BY id_lote
            ) m_lote
            JOIN lote l ON m_lote.id_lote = l.id_lote
            JOIN repuesto r ON l.id_repuesto = r.id_repuesto
            ORDER BY m_lote.total_unidades DESC
            """;
        return jdbcTemplate.queryForList(sql);
    }

    public List<java.util.Map<String, Object>> obtenerComparativaPreciosPromedio() {
        String sql = """
            -- SUBCONSULTA 5 (en SELECT): Precio publicado vs promedio general de precio_manual.
            SELECT
                pm.id_precio,
                pm.id_lote,
                r.nombre AS nombre_repuesto,
                pm.precio_publicado_manual,
                (
                    SELECT ROUND(AVG(precio_publicado_manual), 2)
                    FROM precio_manual
                ) AS promedio_precio_publicado,
                pm.precio_publicado_manual - (
                    SELECT AVG(precio_publicado_manual)
                    FROM precio_manual
                ) AS diferencia_vs_promedio
            FROM precio_manual pm
            JOIN lote l ON pm.id_lote = l.id_lote
            JOIN repuesto r ON l.id_repuesto = r.id_repuesto
            ORDER BY pm.id_precio
            """;
        return jdbcTemplate.queryForList(sql);
    }
    
}