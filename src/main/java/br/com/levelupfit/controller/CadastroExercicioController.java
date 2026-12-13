package br.com.levelupfit.controller;

import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.model.exercicio.GrupoMuscular;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CadastroExercicioController {

    @FXML
    private TextField campoNome;

    @FXML
    private ComboBox<String> comboGrupoMuscular;

    @FXML
    private TextField campoEquipamento;

    @FXML
    private TextArea campoDescricao;

    @FXML
    public void initialize() {

        comboGrupoMuscular.getItems().addAll(
                GrupoMuscular.getGrupos()
        );

    }

    @FXML
    private void cadastrarExercicio() {

        String nome = campoNome.getText().trim();

        String grupoMuscular =
                comboGrupoMuscular.getValue();

        String equipamento =
                campoEquipamento.getText().trim();

        String descricao =
                campoDescricao.getText().trim();

        if (nome.isEmpty()
                || grupoMuscular == null
                || equipamento.isEmpty()
                || descricao.isEmpty()) {

            mostrarAlerta(
                    "Campos obrigatórios",
                    "Preencha todos os campos antes de cadastrar."
            );

            return;
        }

        try {

            DadosAplicacao.getRepositorioExercicios()
                    .cadastrarExercicio(
                            nome,
                            grupoMuscular,
                            equipamento,
                            descricao
                    );

            voltar();

        } catch (IllegalArgumentException e) {

            mostrarAlerta(
                    "Erro no cadastro",
                    e.getMessage()
            );

        }

    }

    @FXML
    private void voltar() {

        Stage palco = (Stage) campoNome
                .getScene()
                .getWindow();

        palco.close();

    }

    private void mostrarAlerta(
            String titulo,
            String mensagem) {

        Alert alerta = new Alert(
                Alert.AlertType.INFORMATION
        );

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();

    }
}
