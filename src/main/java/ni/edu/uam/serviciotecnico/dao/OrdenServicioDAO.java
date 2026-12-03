package ni.edu.uam.serviciotecnico.dao;

import ni.edu.uam.serviciotecnico.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrdenServicioDAO {

    public boolean tieneOrdenes(int idCliente) throws SQLException {

        String sql = """
                SELECT EXISTS (
                    SELECT 1
                    FROM servicios.ordenes_servicio
                    WHERE id_cliente = ?
                )
                """;

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next() && rs.getBoolean(1);
            }
        }
    }
}