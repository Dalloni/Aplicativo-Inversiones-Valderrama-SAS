package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Repuesto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RepuestoRepository {

    private final JdbcTemplate jdbcTemplate;

    public RepuestoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Repuesto> repuestoMapper = (rs, rowNum) -> {
        Repuesto r = new Repuesto();
        r.setIdRepuesto(rs.getInt("id_repuesto"));
        r.setIdCondicion(rs.getInt("id_condicion"));
        r.setIdSubcategoria(rs.getInt("id_subcategoria"));
        r.setIdMarca(rs.getInt("id_marca"));
        r.setIdEstado(rs.getInt("id_estado"));
        r.setIdUnidad(rs.getInt("id_unidad"));
        r.setNombre(rs.getString("nombre"));
        r.setStockMinimo(rs.getInt("stock_minimo"));
        r.setStockMaximo(rs.getInt("stock_maximo"));
        return r;
    };

    public List<Repuesto> listarTodos() {
        String sql = "SELECT * FROM repuesto ORDER BY id_repuesto";
        return jdbcTemplate.query(sql, repuestoMapper);
    }

    public Optional<Repuesto> buscarPorId(int id) {
        String sql = "SELECT * FROM repuesto WHERE id_repuesto = ?";
        List<Repuesto> lista = jdbcTemplate.query(sql, repuestoMapper, id);
        return lista.stream().findFirst();
    }

    public Repuesto crear(Repuesto r) {
        String sql = """
            INSERT INTO repuesto (
                id_condicion, id_subcategoria, id_marca, id_estado, id_unidad,
                nombre, stock_minimo, stock_maximo
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING id_repuesto
            """;
        Integer idGenerado = jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            r.getIdCondicion(),
            r.getIdSubcategoria(),
            r.getIdMarca(),
            r.getIdEstado(),
            r.getIdUnidad(),
            r.getNombre(),
            r.getStockMinimo(),
            r.getStockMaximo()
        );
        r.setIdRepuesto(idGenerado);
        return r;
    }

    public boolean actualizar(int id, Repuesto r) {
        String sql = """
            UPDATE repuesto
            SET id_condicion = ?,
                id_subcategoria = ?,
                id_marca = ?,
                id_estado = ?,
                id_unidad = ?,
                nombre = ?,
                stock_minimo = ?,
                stock_maximo = ?
            WHERE id_repuesto = ?
            """;
        int filas = jdbcTemplate.update(
            sql,
            r.getIdCondicion(),
            r.getIdSubcategoria(),
            r.getIdMarca(),
            r.getIdEstado(),
            r.getIdUnidad(),
            r.getNombre(),
            r.getStockMinimo(),
            r.getStockMaximo(),
            id
        );
        return filas > 0;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM repuesto WHERE id_repuesto = ?";
        return jdbcTemplate.update(sql, id) > 0;
    }
}