package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Proveedor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProveedorRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProveedorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Proveedor> proveedorMapper = (rs, rowNum) -> {
        Proveedor p = new Proveedor();
        p.setIdProveedor(rs.getInt("id_proveedor"));
        p.setContacto(rs.getString("contacto"));
        p.setRazonSocial(rs.getString("razon_social"));
        p.setEmail(rs.getString("email"));
        p.setDireccion(rs.getString("direccion"));
        p.setCiudad(rs.getString("ciudad"));
        p.setNit(rs.getString("nit"));
        p.setQueVende(rs.getString("que_vende"));
        p.setTelefono(rs.getString("telefono"));
        p.setEspecialidad(rs.getString("especialidad"));
        return p;
    };

    public List<Proveedor> listarTodos() {
        return jdbcTemplate.query("SELECT * FROM proveedor ORDER BY id_proveedor", proveedorMapper);
    }

    public Optional<Proveedor> buscarPorId(int id) {
        List<Proveedor> lista = jdbcTemplate.query(
            "SELECT * FROM proveedor WHERE id_proveedor = ?", proveedorMapper, id
        );
        return lista.stream().findFirst();
    }

    public Proveedor crear(Proveedor p) {
        String sql = """
            INSERT INTO proveedor (
                contacto, razon_social, email, direccion, ciudad,
                nit, que_vende, telefono, especialidad
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING id_proveedor
            """;
        Integer idGenerado = jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            p.getContacto(),
            p.getRazonSocial(),
            p.getEmail(),
            p.getDireccion(),
            p.getCiudad(),
            p.getNit(),
            p.getQueVende(),
            p.getTelefono(),
            p.getEspecialidad()
        );
        p.setIdProveedor(idGenerado);
        return p;
    }

    public boolean actualizar(int id, Proveedor p) {
        String sql = """
            UPDATE proveedor
            SET contacto = ?,
                razon_social = ?,
                email = ?,
                direccion = ?,
                ciudad = ?,
                nit = ?,
                que_vende = ?,
                telefono = ?,
                especialidad = ?
            WHERE id_proveedor = ?
            """;
        return jdbcTemplate.update(
            sql,
            p.getContacto(),
            p.getRazonSocial(),
            p.getEmail(),
            p.getDireccion(),
            p.getCiudad(),
            p.getNit(),
            p.getQueVende(),
            p.getTelefono(),
            p.getEspecialidad(),
            id
        ) > 0;
    }

    public boolean eliminar(int id) {
        return jdbcTemplate.update("DELETE FROM proveedor WHERE id_proveedor = ?", id) > 0;
    }
}