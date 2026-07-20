package application;

import java.io.PrintWriter;
import java.io.StringWriter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        try {

            Scene scene = new Scene(
                    FXMLLoader.load(
                            getClass().getResource("/view/seleccion-view.fxml")));

            scene.getStylesheets().add(
                    getClass().getResource("/css/estilo.css").toExternalForm());

            stage.setTitle("Generador de Certificados");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            try (PrintWriter pw = new PrintWriter("error_certificados.txt")) {

                e.printStackTrace(pw);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}