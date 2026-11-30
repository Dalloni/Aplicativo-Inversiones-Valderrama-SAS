package com.aplicativo_inversiones_valderrama_sas.repository.precio;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.aplicativo_inversiones_valderrama_sas.model.precio.ActualizarPrecioRequest;

@Repository
public class PrecioRepository {

    /** Precio vigente de un lote. */
    public record PrecioActual(Integer idPrecio, BigDecimal precioPublicado) {
    }

    private final JdbcTemplate jdbcTemplate;

    public PrecioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /** Lee el precio publicado actual del lote y bloquea la fila hasta terminar la transacción. */
    public Optional<PrecioActual> bloquearPrecioPorLote(Integer idLote) {
        String sql = """
                SELECT id_precio, precio_publicado_manual
                FROM precio_manual
                WHERE id_lote = ?
                FOR UPDATE
                """;
        List<PrecioActual> filas = jdbcTemplate.query(
                sql,
                (rs, n) -> new PrecioActual(rs.getInt("id_precio"), rs.getBigDecimal("precio_publicado_manual")),
                idLote);
        return filas.stream().findFirst();
    }

    public void actualizarPrecioPublicado(Integer idPrecio, BigDecimal nuevoPrecio) {
        String sql = """
                UPDATE precio_manual
                SET precio_publicado_manual = ?
                WHERE id_precio = ?
                """;
        jdbcTemplate.update(sql, nuevoPrecio, idPrecio);
    }

    public Integer insertarHistorial(Integer idPrecio, LocalDate fecha, BigDecimal precioAnterior,
                                     ActualizarPrecioRequest datos) {
        String sql = """
                INSERT INTO historial_precio (
                    id_precio, fecha, precio_anterior, precio_nuevo, responsable, observacion
                )
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING id_historial
                """;
        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                idPrecio,
                fecha,
                precioAnterior,
                datos.nuevoPrecioPublicado(),
                datos.responsable(),
                datos.observacion()
        );
    }
}
