package ni.edu.uam.serviciotecnico.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/bdservicio_tecnico";

    private static final String USUARIO = "postgres";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection conectar() throws SQLException {

        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException("La variable DB_PASSWORD no está configurada.");
        }

        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}