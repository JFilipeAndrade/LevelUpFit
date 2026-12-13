package br.com.levelupfit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage palco) throws IOException {
        FXMLLoader carregador = new FXMLLoader(
                Main.class.getResource(
                        "/br/com/levelupfit/view/LoginView.fxml"
                )
        );

        Scene cena = new Scene(carregador.load(), 360, 800);

        palco.setTitle("LevelUpFit");
        palco.setScene(cena);
        palco.setResizable(false);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
