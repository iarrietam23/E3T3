package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Aplikazioa extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // FXML diseinu fitxategia kargatu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Aplikazioa.fxml"));
        Scene scene = new Scene(loader.load());

        // Leihoa konfiguratu eta erakutsi
        stage.setScene(scene);
        stage.setTitle("Nire JavaFX Aplikazioa");
        stage.show();
    }

    public static void main(String[] args) {
        // Aplikazioa martxan jarri
        launch(args);
    }
}
