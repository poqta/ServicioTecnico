package ni.edu.uam.serviciotecnico.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import ni.edu.uam.serviciotecnico.dao.ClienteDAO;
import ni.edu.uam.serviciotecnico.dao.OrdenServicioDAO;
import ni.edu.uam.serviciotecnico.service.ReporteService;

public class ReporteController {

    @FXML
    private TextField txtIdCliente;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final OrdenServicioDAO ordenDAO = new OrdenServicioDAO();
    private final ReporteService reporteService = new ReporteService();

    @FXML
    private void generarReporteGeneral() {

        try {
            reporteService.generarReporteGeneral();

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR,
                    "Error al generar el reporte", e.getMessage());
        }
    }

    @FXML
    private void generarReporteCliente() {

        String texto = txtIdCliente.getText().trim();

        if (texto.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING,
                    "Campo vacío",
                    "Ingrese el ID del cliente.");
            return;
        }

        int idCliente;

        try {
            idCliente = Integer.parseInt(texto);

            if (idCliente <= 0) {
                mostrarAlerta(Alert.AlertType.WARNING,
                        "ID inválido",
                        "El ID debe ser un entero positivo.");
                return;
            }

        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING,
                    "ID inválido",
                    "Ingrese un número entero válido.");
            return;
        }

        try {
            if (clienteDAO.buscarPorId(idCliente) == null) {
                mostrarAlerta(Alert.AlertType.WARNING,
                        "Cliente no encontrado",
                        "El cliente ingresado no existe.");
                return;
            }

            if (!ordenDAO.tieneOrdenes(idCliente)) {
                mostrarAlerta(Alert.AlertType.INFORMATION,
                        "Sin órdenes",
                        "El cliente no tiene órdenes de servicio.");
                return;
            }

            reporteService.generarReporteCliente(idCliente);

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR,
                    "Error al generar el reporte", e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo,
                               String titulo, String mensaje) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}