package br.com.levelupfit.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.repositorio.RepositorioUsuarios;
import br.com.levelupfit.model.usuario.Usuario;
import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.model.usuario.Personal;

public class LoginController {

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private Button botaoEntrar;

    @FXML
    private Button botaoCriarConta;

    @FXML
    private void entrar() {

        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        if (email.isEmpty() || senha.isEmpty()) {

            mostrarAlerta(
                    "Campos obrigatórios",
                    "Informe seu e-mail e sua senha."
            );

            return;
        }

        RepositorioUsuarios repositorio =
                DadosAplicacao.getRepositorio();

        Usuario usuario = repositorio.autenticar(email, senha);

        if (usuario == null) {

            mostrarAlerta(
                    "Login inválido",
                    "E-mail ou senha incorretos."
            );

            return;
        }

        if (usuario instanceof Aluno) {

            try {
                FXMLLoader carregador = new FXMLLoader(
                        getClass().getResource(
                                "/br/com/levelupfit/view/TelaAlunoView.fxml"
                        )
                );

                Scene cena = new Scene(carregador.load(), 360, 800);
                TelaAlunoController controller = carregador.getController();
                controller.configurarAluno((Aluno) usuario);

                Stage palco = (Stage) campoEmail.getScene().getWindow();
                palco.setScene(cena);

            } catch (IOException e) {
                mostrarAlerta(
                        "Erro",
                        "Não foi possível abrir a tela do Aluno."
                );
                e.printStackTrace();
            }

        }
        else if (usuario instanceof Personal) {

            try {

                FXMLLoader carregador = new FXMLLoader(
                        getClass().getResource(
                                "/br/com/levelupfit/view/TelaPersonalView.fxml"
                        )
                );

                Scene cena = new Scene(
                        carregador.load(),
                        360,
                        800
                );

                TelaPersonalController controller =
                        carregador.getController();

                controller.configurarPersonal((Personal) usuario);

                Stage palco = (Stage) campoEmail
                        .getScene()
                        .getWindow();

                palco.setScene(cena);

            } catch (IOException e) {

                mostrarAlerta(
                        "Erro",
                        "Não foi possível abrir a tela do Personal."
                );

                e.printStackTrace();
            }
        }
    }

    @FXML
    private void criarConta(javafx.event.ActionEvent event)
            throws IOException {

        FXMLLoader carregador = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/EscolhaCadastroView.fxml"
                )
        );

        Scene cena = new Scene(carregador.load(), 360, 800);

        Stage palco = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene()
                .getWindow();

        palco.setScene(cena);
    }


    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
