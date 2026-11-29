package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Ubicacion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UbicacionRepository {

    private final JdbcTemplate jdbcTemplate;

    public UbicacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Ubicacion> ubicacionMapper = (rs, rowNum) -> {
        Ubicacion u = new Ubicacion();
        u.setIdUbicacion(rs.getInt("id_ubicacion"));
        u.setPiso(rs.getString("piso"));
        u.setZona(rs.getString("zona"));
        u.setEstante(rs.getString("estante"));
        u.setNivel(rs.getString("nivel"));
        return u;
    };

    public List<Ubicacion> listarTodas() {
        return jdbcTemplate.query("SELECT * FROM ubicacion ORDER BY id_ubicacion", ubicacionMapper);
    }

    public Optional<Ubicacion> buscarPorId(int id) {
        List<Ubicacion> lista = jdbcTemplate.query(
            "SELECT * FROM ubicacion WHERE id_ubicacion = ?", ubicacionMapper, id
        );
        return lista.stream().findFirst();
    }

    public Ubicacion crear(Ubicacion u) {
        String sql = """
            INSERT INTO ubicacion (piso, zona, estante, nivel)
            VALUES (?, ?, ?, ?)
            RETURNING id_ubicacion
            """;
        Integer idGenerado = jdbcTemplate.queryForObject(
            sql, Integer.class, u.getPiso(), u.getZona(), u.getEstante(), u.getNivel()
        );
        u.setIdUbicacion(idGenerado);
        return u;
    }

    public boolean actualizar(int id, Ubicacion u) {
        String sql = """
            UPDATE ubicacion
            SET piso = ?, zona = ?, estante = ?, nivel = ?
            WHERE id_ubicacion = ?
            """;
        return jdbcTemplate.update(
            sql, u.getPiso(), u.getZona(), u.getEstante(), u.getNivel(), id
        ) > 0;
    }

    public boolean eliminar(int id) {
        return jdbcTemplate.update("DELETE FROM ubicacion WHERE id_ubicacion = ?", id) > 0;
    }
}