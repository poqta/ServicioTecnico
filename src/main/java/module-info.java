module ni.edu.uam.serviciotecnico {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    requires net.sf.jasperreports.core;
    requires net.sf.jasperreports.pdf;

    opens ni.edu.uam.serviciotecnico to javafx.fxml;
    opens ni.edu.uam.serviciotecnico.controller to javafx.fxml;

    exports ni.edu.uam.serviciotecnico;
}