package ni.edu.uam.serviciotecnico.dao;

import ni.edu.uam.serviciotecnico.database.Conexion;
import ni.edu.uam.serviciotecnico.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {

    public Cliente buscarPorId(int idCliente) throws SQLException {

        String sql = """
                SELECT id_cliente, nombre, telefono, correo
                FROM servicios.clientes
                WHERE id_cliente = ?
                """;

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );
                }
            }
        }

        return null;
    }
}