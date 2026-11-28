package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Repuesto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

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

    public List<Repuesto> findAll() {
        String sql = "SELECT * FROM repuesto ORDER BY id_repuesto";
        return jdbcTemplate.query(sql, repuestoMapper);
    }
}