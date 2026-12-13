package br.com.levelupfit.controller;

import br.com.levelupfit.model.usuario.Personal;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;
import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.repositorio.RepositorioUsuarios;

public class CadastroPersonalController {

    @FXML
    private TextField campoNome;
    @FXML
    private TextField campoEmail;
    @FXML
    private PasswordField campoSenha;

    @FXML
    private void voltar(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/EscolhaCadastroView.fxml"
                )
        );

        Scene cena = new Scene(loader.load(), 360, 800);

        Stage palco = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        palco.setScene(cena);
    }

    @FXML
    private void criarConta() {

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Cadastro Personal");
            alerta.setHeaderText(null);
            alerta.setContentText("Preencha todos os campos.");

            alerta.showAndWait();

            return;
        }

        Personal personal = new Personal(
                nome,
                email,
                senha
        );

        RepositorioUsuarios repositorio =
                DadosAplicacao.getRepositorio();

        try {

            // Cadastra o Personal
            repositorio.cadastrarPersonal(personal);

            System.out.println("Personal criado:");
            System.out.println("Nome: " + personal.getNome());
            System.out.println("E-mail: " + personal.getEmail());

            System.out.println(
                    "Quantidade de personals: "
                            + repositorio.getPersonals().getQuantidade()
            );

            // Abre a tela principal do Personal
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/TelaPersonalView.fxml"
                    )
            );

            Scene cena = new Scene(
                    loader.load(),
                    360,
                    800
            );

            // Recupera o Controller da tela
            TelaPersonalController controller =
                    loader.getController();

            // Envia os dados do Personal
            controller.configurarPersonal(personal);

            // Recupera a janela atual
            Stage palco = (Stage) campoNome
                    .getScene()
                    .getWindow();

            // Abre a tela principal
            palco.setScene(cena);

        } catch (IllegalArgumentException e) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Cadastro Personal");
            alerta.setHeaderText(null);
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();

            return;

        } catch (IOException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText(null);
            alerta.setContentText(
                    "O Personal foi cadastrado, mas não foi possível abrir a tela principal."
            );

            alerta.showAndWait();

            e.printStackTrace();
        }
    }
}