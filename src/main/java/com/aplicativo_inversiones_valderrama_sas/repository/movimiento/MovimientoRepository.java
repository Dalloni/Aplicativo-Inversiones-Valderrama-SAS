package com.aplicativo_inversiones_valderrama_sas.repository.movimiento;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.aplicativo_inversiones_valderrama_sas.model.movimiento.MovimientoDiaRequest;

@Repository
public class MovimientoRepository {

    /** Datos del lote que se copian al movimiento (snapshot de nombre y costo). */
    public record DatosLote(String nombreRepuesto, BigDecimal costoUnitarioSinIva) {
    }

    private final JdbcTemplate jdbcTemplate;

    public MovimientoRepository(JdbcTemplate jdbcTemplate) {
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

    /** Lee el saldo y bloquea la fila hasta terminar la transacción, para evitar ventas simultáneas. */
    public Optional<Integer> bloquearSaldo(Integer idLote, Integer idUbicacion) {
        String sql = """
                SELECT cantidad_actual
                FROM saldo_lote_ubicacion
                WHERE id_lote = ? AND id_ubicacion = ?
                FOR UPDATE
                """;
        List<Integer> filas = jdbcTemplate.queryForList(sql, Integer.class, idLote, idUbicacion);
        return filas.stream().findFirst();
    }

    /** Crea el saldo en cero si no existe (las ENTRADAS a una ubicación nueva). */
    public void crearSaldoVacioSiNoExiste(Integer idLote, Integer idUbicacion) {
        String sql = """
                INSERT INTO saldo_lote_ubicacion (id_lote, id_ubicacion, cantidad_actual)
                VALUES (?, ?, 0)
                ON CONFLICT (id_lote, id_ubicacion) DO NOTHING
                """;
        jdbcTemplate.update(sql, idLote, idUbicacion);
    }

    /** El id se genera con seq_movimiento_id (DEFAULT de la columna). */
    public Integer insertarMovimiento(MovimientoDiaRequest datos, DatosLote lote, BigDecimal precioSinIva,
                                      LocalDate fecha, LocalTime hora) {
        String sql = """
                INSERT INTO movimiento_dia (
                    id_cliente, id_proveedor, id_lote, id_ubicacion,
                    costo_unitario_momento_sin_iva, fecha, hora,
                    nombre_producto_snapshot, responsable, precio_sin_iva,
                    cantidad, tipo_movimiento, observacion
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING id_movimiento
                """;
        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                datos.idCliente(),
                datos.idProveedor(),
                datos.idLote(),
                datos.idUbicacion(),
                lote.costoUnitarioSinIva(),
                fecha,
                hora,
                lote.nombreRepuesto(),
                datos.responsable(),
                precioSinIva,
                datos.cantidad(),
                datos.tipoMovimiento(),
                datos.observacion()
        );
    }

    /** Suma (delta positivo) o resta (delta negativo) al saldo y devuelve la nueva cantidad. */
    public Integer actualizarSaldo(Integer idLote, Integer idUbicacion, int delta) {
        String sql = """
                UPDATE saldo_lote_ubicacion
                SET cantidad_actual = cantidad_actual + ?
                WHERE id_lote = ? AND id_ubicacion = ?
                RETURNING cantidad_actual
                """;
        return jdbcTemplate.queryForObject(sql, Integer.class, delta, idLote, idUbicacion);
    }
}
