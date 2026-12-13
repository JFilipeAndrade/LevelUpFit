package br.com.levelupfit.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ComboBox;
import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.repositorio.RepositorioUsuarios;

public class CadastroAlunoController {

    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private RadioButton radioMasculino;

    @FXML
    private RadioButton radioFeminino;

    @FXML
    private RadioButton radioOutro;

    @FXML
    private TextField campoPeso;

    @FXML
    private TextField campoAltura;

    @FXML
    private TextField campoIdade;

    @FXML
    private ComboBox<String> comboObjetivo;

    @FXML
    private void voltar(ActionEvent event) throws IOException {

        FXMLLoader carregador = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/EscolhaCadastroView.fxml"
                )
        );

        Scene cena = new Scene(carregador.load(), 360, 800);

        Stage palco = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        palco.setScene(cena);
    }

    @FXML
    private void criarConta() {

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        String pesoTexto = campoPeso.getText().trim();
        String alturaTexto = campoAltura.getText().trim();
        String idadeTexto = campoIdade.getText().trim();

        String objetivo = comboObjetivo.getValue();

        boolean generoSelecionado =
                radioMasculino.isSelected()
                        || radioFeminino.isSelected()
                        || radioOutro.isSelected();

        if (nome.isEmpty()
                || email.isEmpty()
                || senha.isEmpty()
                || pesoTexto.isEmpty()
                || alturaTexto.isEmpty()
                || idadeTexto.isEmpty()
                || !generoSelecionado
                || objetivo == null) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Cadastro");
            alerta.setHeaderText(null);
            alerta.setContentText("Preencha todos os campos.");
            alerta.showAndWait();
            return;
        }

        String genero;

        if (radioMasculino.isSelected()) {
            genero = "Masculino";
        } else if (radioFeminino.isSelected()) {
            genero = "Feminino";
        } else {
            genero = "Outro";
        }

        int idade;
        double peso;
        double altura;

        try {
            idade = Integer.parseInt(idadeTexto);
            peso = Double.parseDouble(pesoTexto);
            altura = Double.parseDouble(alturaTexto);
        } catch (NumberFormatException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Cadastro");
            alerta.setHeaderText(null);
            alerta.setContentText("Confira os valores de idade, peso e altura.");
            alerta.showAndWait();
            return;
        }

        Aluno aluno = new Aluno(
                nome,
                email,
                senha,
                genero,
                idade,
                peso,
                altura,
                objetivo
        );

        RepositorioUsuarios repositorio = DadosAplicacao.getRepositorio();

        try {
            repositorio.cadastrarAluno(aluno);

            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/TelaAlunoView.fxml"
                    )
            );

            Parent raiz = carregador.load();

            TelaAlunoController controlador = carregador.getController();
            controlador.configurarAluno(aluno);

            Scene cena = new Scene(raiz, 360, 800);

            Stage palco = (Stage) campoNome.getScene().getWindow();
            palco.setScene(cena);
            palco.setTitle("LevelUpFit");

        } catch (IllegalArgumentException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Cadastro Aluno");
            alerta.setHeaderText(null);
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText(null);
            alerta.setContentText(
                    "A conta foi cadastrada, mas não foi possível abrir a tela do aluno."
            );
            alerta.showAndWait();
        }
    }

    @FXML
    public void initialize() {

        // Grupo de gênero
        ToggleGroup grupoGenero = new ToggleGroup();

        radioMasculino.setToggleGroup(grupoGenero);
        radioFeminino.setToggleGroup(grupoGenero);
        radioOutro.setToggleGroup(grupoGenero);

        // Campos que aceitam somente números
        configurarCampoNumerico(campoPeso);
        configurarCampoNumerico(campoAltura);
        configurarCampoNumerico(campoIdade);

        // Opções de objetivo principal
        comboObjetivo.getItems().addAll(
                "Força",
                "Emagrecer",
                "Resistência"
        );
    }

    private void configurarCampoNumerico(TextField campo) {

        campo.textProperty().addListener((observable, antigo, novo) -> {

            if (!novo.matches("\\d*")) {
                campo.setText(novo.replaceAll("[^\\d]", ""));
            }
        });
    }
}
