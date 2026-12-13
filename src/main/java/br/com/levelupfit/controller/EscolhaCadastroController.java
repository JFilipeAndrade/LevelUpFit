
package br.com.levelupfit.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.IOException;

public class EscolhaCadastroController {

    @FXML
    private void aluno(ActionEvent event) throws IOException {

        FXMLLoader carregador = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/CadastroAlunoView.fxml"
                )
        );

        Scene cena = new Scene(carregador.load(), 360, 800);

        Stage palco = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        palco.setScene(cena);
    }


    @FXML
    private void personal(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/CadastroPersonalView.fxml"
                )
        );

        Scene cena = new Scene(loader.load(), 360, 800);

        Stage palco = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        palco.setScene(cena);
    }

    @FXML
    private void voltar(ActionEvent event) throws IOException {

        FXMLLoader carregador = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/LoginView.fxml"
                )
        );

        Scene cena = new Scene(carregador.load(), 360, 800);

        Stage palco = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        palco.setScene(cena);
    }
}
