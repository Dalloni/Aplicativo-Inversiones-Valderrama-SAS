package com.aplicativo_inversiones_valderrama_sas.repository;

import com.aplicativo_inversiones_valderrama_sas.model.Cliente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepository {

    private final JdbcTemplate jdbcTemplate;

    public ClienteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Cliente> clienteMapper = (rs, rowNum) -> {
        Cliente c = new Cliente();
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setRazonSocial(rs.getString("razon_social"));
        c.setContacto(rs.getString("contacto"));
        c.setEspecialidad(rs.getString("especialidad"));
        c.setEmail(rs.getString("email"));
        c.setDireccion(rs.getString("direccion"));
        c.setCiudad(rs.getString("ciudad"));
        c.setNit(rs.getString("nit"));
        c.setQueSeVende(rs.getString("que_se_vende"));
        c.setTelefono(rs.getString("telefono"));
        return c;
    };

    public List<Cliente> listarTodos() {
        return jdbcTemplate.query("SELECT * FROM cliente ORDER BY id_cliente", clienteMapper);
    }

    public Optional<Cliente> buscarPorId(int id) {
        List<Cliente> lista = jdbcTemplate.query(
            "SELECT * FROM cliente WHERE id_cliente = ?", clienteMapper, id
        );
        return lista.stream().findFirst();
    }

    public Cliente crear(Cliente c) {
        String sql = """
            INSERT INTO cliente (
                razon_social, contacto, especialidad, email, direccion,
                ciudad, nit, que_se_vende, telefono
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING id_cliente
            """;
        Integer idGenerado = jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            c.getRazonSocial(),
            c.getContacto(),
            c.getEspecialidad(),
            c.getEmail(),
            c.getDireccion(),
            c.getCiudad(),
            c.getNit(),
            c.getQueSeVende(),
            c.getTelefono()
        );
        c.setIdCliente(idGenerado);
        return c;
    }

    public boolean actualizar(int id, Cliente c) {
        String sql = """
            UPDATE cliente
            SET razon_social = ?,
                contacto = ?,
                especialidad = ?,
                email = ?,
                direccion = ?,
                ciudad = ?,
                nit = ?,
                que_se_vende = ?,
                telefono = ?
            WHERE id_cliente = ?
            """;
        return jdbcTemplate.update(
            sql,
            c.getRazonSocial(),
            c.getContacto(),
            c.getEspecialidad(),
            c.getEmail(),
            c.getDireccion(),
            c.getCiudad(),
            c.getNit(),
            c.getQueSeVende(),
            c.getTelefono(),
            id
        ) > 0;
    }

    public boolean eliminar(int id) {
        return jdbcTemplate.update("DELETE FROM cliente WHERE id_cliente = ?", id) > 0;
    }
}