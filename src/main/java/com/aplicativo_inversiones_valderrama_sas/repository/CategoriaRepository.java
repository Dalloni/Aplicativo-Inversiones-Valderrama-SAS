package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Categoria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CategoriaRepository {

    private final JdbcTemplate jdbcTemplate;

    public CategoriaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Categoria> categoriaMapper = (rs, rowNum) -> {
        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("id_categoria"));
        c.setNombre(rs.getString("nombre"));
        return c;
    };

    public List<Categoria> listarTodas() {
        return jdbcTemplate.query("SELECT * FROM categoria ORDER BY id_categoria", categoriaMapper);
    }

    public Optional<Categoria> buscarPorId(int id) {
        List<Categoria> lista = jdbcTemplate.query(
            "SELECT * FROM categoria WHERE id_categoria = ?", categoriaMapper, id
        );
        return lista.stream().findFirst();
    }

    public Categoria crear(Categoria c) {
        Integer idGenerado = jdbcTemplate.queryForObject(
            "INSERT INTO categoria (nombre) VALUES (?) RETURNING id_categoria",
            Integer.class,
            c.getNombre()
        );
        c.setIdCategoria(idGenerado);
        return c;
    }

    public boolean actualizar(int id, Categoria c) {
        return jdbcTemplate.update(
            "UPDATE categoria SET nombre = ? WHERE id_categoria = ?",
            c.getNombre(),
            id
        ) > 0;
    }

    public boolean eliminar(int id) {
        return jdbcTemplate.update("DELETE FROM categoria WHERE id_categoria = ?", id) > 0;
    }
}