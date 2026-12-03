package ni.edu.uam.serviciotecnico.database;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = Conexion.conectar()) {

            System.out.println("Conexión exitosa a PostgreSQL.");

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}