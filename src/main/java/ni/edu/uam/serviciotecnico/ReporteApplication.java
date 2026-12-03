package ni.edu.uam.serviciotecnico;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ReporteApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                       ReporteApplication.class.getResource("reportes-servicio.fxml")  );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("Gestión de órdenes de servicio técnico");
        stage.setScene(scene);

        stage.sizeToScene();
        stage.setMinWidth(stage.getWidth());
        stage.setMinHeight(stage.getHeight());

        stage.setResizable(true);
        stage.centerOnScreen();
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}