package cl.duoc.mediastock;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            URL fxmlLocation = getClass().getResource("/MainView.fxml");
            if (fxmlLocation == null) {
                throw new IOException("No se encontró el archivo /MainView.fxml en src/main/resources/");
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            Scene scene = new Scene(root, 920, 620);
            primaryStage.setTitle("MediaStock - Sistema de Gestión de Inventario");
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(550);
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("Error crítico al cargar la interfaz gráfica:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}