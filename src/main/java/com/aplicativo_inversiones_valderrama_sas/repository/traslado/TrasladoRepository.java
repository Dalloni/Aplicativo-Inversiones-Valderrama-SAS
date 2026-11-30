package com.aplicativo_inversiones_valderrama_sas.repository.traslado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;

@Repository
public class TrasladoRepository {

    /** Datos del lote que se copian a los movimientos (snapshot de nombre y costo). */
    public record DatosLote(String nombreRepuesto, BigDecimal costoUnitarioSinIva) {
    }

    private final JdbcTemplate jdbcTemplate;

    public TrasladoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<DatosLote> buscarDatosLote(Integer idLote) {
        String sql = """
                SELECT r.nombre, l.costo_unitario_sin_iva
                FROM lote l
                JOIN repuesto r ON r.id_repuesto = l.id_repuesto
                WHERE l.id_lote = ?
                """;
        List<DatosLote> filas = jdbcTemplate.query(
                sql,
                (rs, n) -> new DatosLote(rs.getString("nombre"), rs.getBigDecimal("costo_unitario_sin_iva")),
                idLote);
        return filas.stream().findFirst();
    }

    public boolean existeUbicacion(Integer idUbicacion) {
        Integer total = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM ubicacion WHERE id_ubicacion = ?", Integer.class, idUbicacion);
        return total != null && total > 0;
    }

    /**
     * Bloquea los saldos existentes del lote en las dos ubicaciones, siempre en orden de id_ubicacion
     * (así dos traslados opuestos simultáneos no se bloquean entre sí). Devuelve ubicación -> cantidad.
     */
    public Map<Integer, Integer> bloquearSaldos(Integer idLote, Integer ubicacionA, Integer ubicacionB) {
        String sql = """
                SELECT id_ubicacion, cantidad_actual
                FROM saldo_lote_ubicacion
                WHERE id_lote = ? AND id_ubicacion IN (?, ?)
                ORDER BY id_ubicacion
                FOR UPDATE
                """;
        Map<Integer, Integer> saldos = new HashMap<>();
        jdbcTemplate.query(sql,
                (RowCallbackHandler) rs -> saldos.put(rs.getInt("id_ubicacion"), rs.getInt("cantidad_actual")),
                idLote, ubicacionA, ubicacionB);
        return saldos;
    }

    /** Resta unidades del saldo de origen y devuelve la nueva cantidad. */
    public Integer restarSaldo(Integer idLote, Integer idUbicacion, int cantidad) {
        String sql = """
                UPDATE saldo_lote_ubicacion
                SET cantidad_actual = cantidad_actual - ?
                WHERE id_lote = ? AND id_ubicacion = ?
                RETURNING cantidad_actual
                """;
        return jdbcTemplate.queryForObject(sql, Integer.class, cantidad, idLote, idUbicacion);
    }

    /** Suma unidades al saldo de destino, creándolo si no existe, y devuelve la nueva cantidad. */
    public Integer sumarOCrearSaldo(Integer idLote, Integer idUbicacion, int cantidad) {
        String sql = """
                INSERT INTO saldo_lote_ubicacion (id_lote, id_ubicacion, cantidad_actual)
                VALUES (?, ?, ?)
                ON CONFLICT (id_lote, id_ubicacion)
                DO UPDATE SET cantidad_actual =
                    saldo_lote_ubicacion.cantidad_actual + EXCLUDED.cantidad_actual
                RETURNING cantidad_actual
                """;
        return jdbcTemplate.queryForObject(sql, Integer.class, idLote, idUbicacion, cantidad);
    }

    /** Registra una pata del traslado en movimiento_dia (sin cliente ni proveedor). */
    public Integer insertarMovimiento(Integer idLote, Integer idUbicacion, DatosLote lote, int cantidad,
                                      String tipoMovimiento, String responsable, String observacion,
                                      LocalDate fecha, LocalTime hora) {
        String sql = """
                INSERT INTO movimiento_dia (
                    id_cliente, id_proveedor, id_lote, id_ubicacion,
                    costo_unitario_momento_sin_iva, fecha, hora,
                    nombre_producto_snapshot, responsable, precio_sin_iva,
                    cantidad, tipo_movimiento, observacion
                )
                VALUES (NULL, NULL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING id_movimiento
                """;
        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                idLote,
                idUbicacion,
                lote.costoUnitarioSinIva(),
                fecha,
                hora,
                lote.nombreRepuesto(),
                responsable,
                lote.costoUnitarioSinIva(),
                cantidad,
                tipoMovimiento,
                observacion
        );
    }
}
