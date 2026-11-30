package com.aplicativo_inversiones_valderrama_sas.repository.cierre;

import java.time.LocalDateTime;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.aplicativo_inversiones_valderrama_sas.model.cierre.CierreDiarioRequest;

@Repository
public class CierreRepository {

    private final JdbcTemplate jdbcTemplate;

    public CierreRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int contarMovimientosDia() {
        Integer total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM movimiento_dia", Integer.class);
        return total == null ? 0 : total;
    }

    public Integer insertarCierre(CierreDiarioRequest datos, String archivoExcel, String archivoPdf,
                                  LocalDateTime fechaHoraCierre) {
        String sql = """
                INSERT INTO cierre_diario (
                    archivo_excel, observacion, fecha_hora_cierre, responsable, archivo_pdf
                )
                VALUES (?, ?, ?, ?, ?)
                RETURNING id_cierre
                """;
        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                archivoExcel,
                datos.observacion(),
                fechaHoraCierre,
                datos.responsable(),
                archivoPdf
        );
    }

    /**
     * Mueve todo movimiento_dia a movimiento_historico (conservando id_movimiento) y deja
     * movimiento_dia vacío. Se hace en una sola sentencia (DELETE ... RETURNING dentro de un CTE)
     * para que un movimiento registrado en paralelo no se pierda ni quede sin copiar.
     * Devuelve cuántas filas se trasladaron.
     */
    public int trasladarMovimientosAlHistorico(Integer idCierre) {
        String sql = """
                WITH movidos AS (
                    DELETE FROM movimiento_dia
                    RETURNING id_movimiento, id_cliente, id_proveedor, id_lote, id_ubicacion,
                              costo_unitario_momento_sin_iva, fecha, hora, nombre_producto_snapshot,
                              responsable, precio_sin_iva, cantidad, tipo_movimiento, observacion
                )
                INSERT INTO movimiento_historico (
                    id_movimiento, id_cierre, id_cliente, id_proveedor, id_lote, id_ubicacion,
                    costo_unitario_momento_sin_iva, fecha, hora, nombre_producto_snapshot,
                    responsable, precio_sin_iva, cantidad, tipo_movimiento, observacion
                )
                SELECT id_movimiento, ?, id_cliente, id_proveedor, id_lote, id_ubicacion,
                       costo_unitario_momento_sin_iva, fecha, hora, nombre_producto_snapshot,
                       responsable, precio_sin_iva, cantidad, tipo_movimiento, observacion
                FROM movidos
                """;
        return jdbcTemplate.update(sql, idCierre);
    }
}
