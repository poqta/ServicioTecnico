package ni.edu.uam.serviciotecnico.service;

import ni.edu.uam.serviciotecnico.database.Conexion;
import net.sf.jasperreports.engine.*;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ReporteService {

    public void generarReporteGeneral()
            throws JRException, SQLException, IOException {

        generarReporte(
                "/reportes/ReporteGeneralOrdenes.jrxml",
                new HashMap<>()
        );
    }

    public void generarReporteCliente(int idCliente)
            throws JRException, SQLException, IOException {

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("P_ID_CLIENTE", idCliente);

        generarReporte(
                "/reportes/ReporteOrdenesCliente.jrxml",
                parametros
        );
    }

    private void generarReporte(String ruta,
                                Map<String, Object> parametros)
            throws JRException, SQLException, IOException {

        try (Connection conexion = Conexion.conectar();
             InputStream archivo = getClass().getResourceAsStream(ruta)) {

            if (archivo == null) {
                throw new IOException("No se encontró el reporte: " + ruta);
            }

            // Compilar y llenar el reporte
            JasperReport reporte =
                    JasperCompileManager.compileReport(archivo);

            JasperPrint reporteLleno =
                    JasperFillManager.fillReport(
                            reporte, parametros, conexion
                    );

            // Generar y abrir el PDF
            File pdf = File.createTempFile("ReporteServicio_", ".pdf");

            JasperExportManager.exportReportToPdfFile(
                    reporteLleno, pdf.getAbsolutePath()
            );

            Desktop.getDesktop().open(pdf);
        }
    }
}