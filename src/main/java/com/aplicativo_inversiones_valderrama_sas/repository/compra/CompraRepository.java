package com.aplicativo_inversiones_valderrama_sas.repository.compra;

import com.aplicativo_inversiones_valderrama_sas.model.compra.CompraIngresoRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CompraRepository {

    private final JdbcTemplate jdbcTemplate;

    public CompraRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Integer insertarCompra(CompraIngresoRequest datos) {
        String sql = """
                INSERT INTO compra (
                    id_proveedor, total, numero_factura, fecha_compra,
                    subtotal, descuento, impuestos, observacion
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING id_compra
                """;

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                datos.idProveedor(),
                datos.total(),
                datos.numeroFactura(),
                datos.fechaCompra(),
                datos.subtotal(),
                datos.descuento(),
                datos.impuestos(),
                datos.observacion()
        );
    }

    public Integer insertarLote(Integer idCompra, CompraIngresoRequest datos) {
        String sql = """
                INSERT INTO lote (
                    id_repuesto, id_compra, cantidad_recibida,
                    costo_unitario_sin_iva, costo_unitario_factura, iva_incluido
                )
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING id_lote
                """;

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                datos.idRepuesto(),
                idCompra,
                datos.cantidadRecibida(),
                datos.costoUnitarioSinIva(),
                datos.costoUnitarioFactura(),
                datos.ivaIncluido()
        );
    }

    public Integer crearOSumarSaldo(Integer idLote, CompraIngresoRequest datos) {
        String sql = """
                INSERT INTO saldo_lote_ubicacion (
                    id_lote, id_ubicacion, cantidad_actual
                )
                VALUES (?, ?, ?)
                ON CONFLICT (id_lote, id_ubicacion)
                DO UPDATE SET cantidad_actual =
                    saldo_lote_ubicacion.cantidad_actual + EXCLUDED.cantidad_actual
                RETURNING cantidad_actual
                """;

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                idLote,
                datos.idUbicacion(),
                datos.cantidadRecibida()
        );
    }
}
