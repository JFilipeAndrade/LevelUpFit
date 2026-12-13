package br.com.levelupfit.controller;

import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.exercicio.Exercicio;
import br.com.levelupfit.model.exercicio.ExercicioTreino;
import br.com.levelupfit.model.usuario.Aluno;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import br.com.levelupfit.model.usuario.Personal;
import br.com.levelupfit.model.treino.Treino;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.util.Optional;

public class MontagemTreinoController {

    @FXML
    private Label labelNomeAluno;

    @FXML
    private VBox painelExercicios;

    private Aluno aluno;

    // Lista que armazenará os exercícios deste treino.
    private ListaDinamica<ExercicioTreino> exerciciosTreino =
            new ListaDinamica<>(10);

    public void configurarAluno(Aluno aluno) {
        this.aluno = aluno;

        if (aluno != null) {
            labelNomeAluno.setText(aluno.getNome());
        }
    }

    @FXML
    private void adicionarExercicio() {

        // Verifica o limite de exercícios.
        if (exerciciosTreino.estaCheia()) {

            mostrarAlerta(
                    "Limite atingido",
                    "O treino pode ter no máximo 10 exercícios."
            );

            return;
        }

        // Obtém os exercícios cadastrados.
        ListaDinamica<Exercicio> listaExercicios =
                DadosAplicacao.getRepositorioExercicios()
                        .getExercicios();

        if (listaExercicios.estaVazia()) {

            mostrarAlerta(
                    "Nenhum exercício cadastrado",
                    "Cadastre exercícios na biblioteca antes de montar o treino."
            );

            return;
        }

        // Transforma a lista dinâmica em opções.
        Object[] todosExercicios =
                listaExercicios.selecionarTodos();

        java.util.List<Exercicio> opcoes =
                new java.util.ArrayList<>();

        for (Object objeto : todosExercicios) {

            Exercicio exercicio = (Exercicio) objeto;

            opcoes.add(exercicio);
        }

        // Cria a janela personalizada.
        Dialog<Exercicio> dialog = new Dialog<>();

        dialog.setTitle("Adicionar exercício");
        dialog.setHeaderText(null);

        // Botões.
        ButtonType continuar =
                new ButtonType("CONTINUAR");

        ButtonType cancelar =
                ButtonType.CANCEL;

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(continuar, cancelar);

        // Título.
        Label titulo = new Label(
                "ADICIONAR EXERCÍCIO"
        );

        titulo.setStyle(
                "-fx-text-fill: #A66BFF;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        // Texto auxiliar.
        Label mensagem = new Label(
                "Selecione um exercício da biblioteca"
        );

        mensagem.setStyle(
                "-fx-text-fill: #aaaaaa;" +
                        "-fx-font-size: 13px;"
        );

        // Seleção dos exercícios.
        ComboBox<Exercicio> comboExercicios =
                new ComboBox<>();

        comboExercicios.getItems().addAll(opcoes);

        comboExercicios.setMaxWidth(Double.MAX_VALUE);

        comboExercicios.setPromptText(
                "Escolha um exercício"
        );

        // Seleciona o primeiro exercício.
        comboExercicios.getSelectionModel()
                .selectFirst();


        // Estilo do texto selecionado no ComboBox.
        comboExercicios.setButtonCell(
                new ListCell<Exercicio>() {

                    @Override
                    protected void updateItem(
                            Exercicio item,
                            boolean vazio) {

                        super.updateItem(item, vazio);

                        if (vazio || item == null) {

                            setText(null);

                        } else {

                            setText(item.getNome());
                        }

                        setStyle(
                                "-fx-text-fill: white;" +
                                        "-fx-background-color: #292929;" +
                                        "-fx-font-size: 14px;"
                        );
                    }
                }
        );

        // Estilo dos exercícios que aparecem
        // quando o ComboBox é aberto.
        comboExercicios.setCellFactory(
                lista -> new ListCell<Exercicio>() {

                    @Override
                    protected void updateItem(
                            Exercicio item,
                            boolean vazio) {

                        super.updateItem(item, vazio);

                        if (vazio || item == null) {

                            setText(null);

                        } else {

                            setText(item.getNome());
                        }

                        setStyle(
                                "-fx-text-fill: white;" +
                                        "-fx-background-color: #292929;" +
                                        "-fx-font-size: 14px;" +
                                        "-fx-padding: 10;"
                        );
                    }
                }
        );


        comboExercicios.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 8;"
        );

        // Grupo muscular.
        Label grupo = new Label();

        grupo.setStyle(
                "-fx-text-fill: #aaaaaa;" +
                        "-fx-font-size: 13px;"
        );

        // Atualiza o grupo quando muda o exercício.
        comboExercicios.setOnAction(event -> {

            Exercicio selecionado =
                    comboExercicios.getValue();

            if (selecionado != null) {

                grupo.setText(
                        "Grupo muscular: " +
                                selecionado.getGrupoMuscular()
                );
            }
        });

        // Exibe o grupo do primeiro exercício.
        Exercicio primeiro =
                comboExercicios.getValue();

        if (primeiro != null) {

            grupo.setText(
                    "Grupo muscular: " +
                            primeiro.getGrupoMuscular()
            );
        }

        // Layout.
        VBox conteudo = new VBox(
                12,
                titulo,
                mensagem,
                comboExercicios,
                grupo
        );

        conteudo.setPadding(new Insets(20));

        conteudo.setStyle(
                "-fx-background-color: #1e1e1e;"
        );

        dialog.getDialogPane()
                .setContent(conteudo);

        dialog.getDialogPane()
                .setMinWidth(320);

        dialog.getDialogPane()
                .setStyle(
                        "-fx-background-color: #1e1e1e;"
                );

        // Estilo do botão continuar.
        Button botaoContinuar =
                (Button) dialog.getDialogPane()
                        .lookupButton(continuar);

        botaoContinuar.setStyle(
                "-fx-background-color: #A66BFF;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;"
        );

        // Estilo do botão cancelar.
        Button botaoCancelar =
                (Button) dialog.getDialogPane()
                        .lookupButton(cancelar);

        botaoCancelar.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        // Retorna o exercício selecionado.
        dialog.setResultConverter(botao -> {

            if (botao == continuar) {

                return comboExercicios.getValue();
            }

            return null;
        });

        // Abre a janela.
        Optional<Exercicio> resultado =
                dialog.showAndWait();

        if (resultado.isEmpty()) {
            return;
        }

        // Abre a configuração de séries, repetições e carga.
        configurarExercicio(resultado.get());
    }

    @FXML
    private void voltar() {
        Stage stage = (Stage) labelNomeAluno.getScene().getWindow();
        stage.close();
    }

    private void configurarExercicio(Exercicio exercicio) {

        Dialog<ButtonType> dialog = new Dialog<>();

        dialog.setTitle("Configurar exercício");
        dialog.setHeaderText(null);

        // Botões da janela.
        ButtonType adicionar = new ButtonType("ADICIONAR");
        ButtonType cancelar = ButtonType.CANCEL;

        dialog.getDialogPane().getButtonTypes().addAll(
                adicionar,
                cancelar
        );

        // Nome do exercício.
        Label nome = new Label(exercicio.getNome());

        nome.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;"
        );

        // Grupo muscular.
        Label grupo = new Label(exercicio.getGrupoMuscular());

        grupo.setStyle(
                "-fx-text-fill: #aaaaaa;" +
                        "-fx-font-size: 14px;"
        );

        // Campos numéricos.
        TextField campoSeries = new TextField();
        TextField campoRepeticoes = new TextField();
        TextField campoCarga = new TextField();

        campoSeries.setPromptText("Ex.: 4");
        campoRepeticoes.setPromptText("Ex.: 12");
        campoCarga.setPromptText("Ex.: 20 ou 12,5");

        // Séries: somente números inteiros.
        campoSeries.setTextFormatter(
                new TextFormatter<String>(change -> {

                    String texto = change.getControlNewText();

                    if (texto.matches("\\d*")) {
                        return change;
                    }

                    return null;
                })
        );

        // Repetições: somente números inteiros.
        campoRepeticoes.setTextFormatter(
                new TextFormatter<String>(change -> {

                    String texto = change.getControlNewText();

                    if (texto.matches("\\d*")) {
                        return change;
                    }

                    return null;
                })
        );

        // Carga: números e apenas um separador decimal.
        campoCarga.setTextFormatter(
                new TextFormatter<String>(change -> {

                    String texto = change.getControlNewText();

                    if (texto.matches("\\d*([.,]\\d*)?")) {
                        return change;
                    }

                    return null;
                })
        );

        // Estilo dos campos.
        campoSeries.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;"
        );

        campoRepeticoes.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;"
        );

        campoCarga.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;"
        );

        // Layout da janela.
        GridPane grade = new GridPane();

        grade.setHgap(12);
        grade.setVgap(12);
        grade.setPadding(new Insets(20));

        Label labelSeries = new Label("Séries");
        Label labelRepeticoes = new Label("Repetições");
        Label labelCarga = new Label("Carga (kg)");

        labelSeries.setStyle("-fx-text-fill: white;");
        labelRepeticoes.setStyle("-fx-text-fill: white;");
        labelCarga.setStyle("-fx-text-fill: white;");

        // Cabeçalho.
        grade.add(nome, 0, 0, 2, 1);
        grade.add(grupo, 0, 1, 2, 1);

        // Campos.
        grade.add(labelSeries, 0, 2);
        grade.add(campoSeries, 1, 2);

        grade.add(labelRepeticoes, 0, 3);
        grade.add(campoRepeticoes, 1, 3);

        grade.add(labelCarga, 0, 4);
        grade.add(campoCarga, 1, 4);

        GridPane.setHgrow(
                campoSeries,
                Priority.ALWAYS
        );

        GridPane.setHgrow(
                campoRepeticoes,
                Priority.ALWAYS
        );

        GridPane.setHgrow(
                campoCarga,
                Priority.ALWAYS
        );

        dialog.getDialogPane().setContent(grade);

        // Fundo escuro da janela.
        dialog.getDialogPane().setStyle(
                "-fx-background-color: #1e1e1e;"
        );

        // Estilo dos botões.
        Button botaoAdicionar =
                (Button) dialog.getDialogPane()
                        .lookupButton(adicionar);

        botaoAdicionar.setStyle(
                "-fx-background-color: #A66BFF;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;"
        );

        Button botaoCancelar =
                (Button) dialog.getDialogPane()
                        .lookupButton(cancelar);

        botaoCancelar.setStyle(
                "-fx-background-color: #292929;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        // Centraliza a janela.
        dialog.getDialogPane().setMinWidth(320);

        // Aguarda a confirmação.
        Optional<ButtonType> resposta =
                dialog.showAndWait();

        if (resposta.isEmpty() ||
                resposta.get() != adicionar) {

            return;
        }

        // Validação dos campos.
        String textoSeries = campoSeries.getText().trim();
        String textoRepeticoes =
                campoRepeticoes.getText().trim();

        String textoCarga = campoCarga.getText()
                .trim()
                .replace(",", ".");

        if (textoSeries.isEmpty() ||
                textoRepeticoes.isEmpty() ||
                textoCarga.isEmpty()) {

            mostrarAlerta(
                    "Campos obrigatórios",
                    "Preencha séries, repetições e carga."
            );

            return;
        }

        try {

            int series = Integer.parseInt(textoSeries);

            int repeticoes =
                    Integer.parseInt(textoRepeticoes);

            double carga =
                    Double.parseDouble(textoCarga);

            if (series <= 0 || repeticoes <= 0) {

                mostrarAlerta(
                        "Valores inválidos",
                        "Séries e repetições devem ser maiores que zero."
                );

                return;
            }

            if (carga < 0 ||
                    Double.isInfinite(carga) ||
                    Double.isNaN(carga)) {

                mostrarAlerta(
                        "Carga inválida",
                        "Informe uma carga válida e não negativa."
                );

                return;
            }

            // Cria o exercício configurado.
            ExercicioTreino item =
                    new ExercicioTreino(
                            exercicio,
                            series,
                            repeticoes,
                            carga
                    );

            // Adiciona ao final da lista.
            exerciciosTreino.anexar(item);

            // Atualiza a tela.
            atualizarPainelExercicios();

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Valores inválidos",
                    "Confira os números informados."
            );
        }
    }

    private Integer solicitarInteiro(
            String titulo,
            String mensagem
    ) {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle(titulo);
        dialog.setHeaderText(mensagem);
        dialog.setContentText("Quantidade:");

        Optional<String> resultado = dialog.showAndWait();

        if (resultado.isEmpty()) {
            return null;
        }

        try {
            return Integer.parseInt(resultado.get().trim());

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Valor inválido",
                    "Digite um número inteiro válido."
            );

            return null;
        }
    }

    private Double solicitarCarga() {

        TextInputDialog dialog = new TextInputDialog("0");

        dialog.setTitle("Carga");
        dialog.setHeaderText("Informe a carga do exercício");
        dialog.setContentText("Carga em kg:");

        Optional<String> resultado = dialog.showAndWait();

        if (resultado.isEmpty()) {
            return null;
        }

        try {

            String valor = resultado.get()
                    .trim()
                    .replace(",", ".");

            return Double.parseDouble(valor);

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Carga inválida",
                    "Digite um número válido para a carga."
            );

            return null;
        }
    }

    private void atualizarPainelExercicios() {

        painelExercicios.getChildren().clear();

        if (exerciciosTreino.estaVazia()) {

            Label mensagem = new Label(
                    "Nenhum exercício adicionado"
            );

            mensagem.setStyle(
                    "-fx-text-fill: #888888;" +
                            "-fx-font-size: 14px;"
            );

            painelExercicios.getChildren().add(mensagem);

            return;
        }

        // Percorre a lista na ordem atual.
        for (int i = 0;
             i < exerciciosTreino.getQuantidade();
             i++) {

            ExercicioTreino item =
                    exerciciosTreino.selecionar(i);

            Exercicio exercicio = item.getExercicio();

            // Nome e informações do exercício.
            Label descricao = new Label(
                    exercicio.getNome() +
                            "\n" +
                            item.getSeries() + " séries x " +
                            item.getRepeticoes() + " repetições" +
                            "\nCarga: " +
                            item.getCarga() + " kg"
            );

// Estilo do texto.
            descricao.setStyle(
                    "-fx-text-fill: #FFFFFF;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;"
            );

// Permite quebrar o texto em linhas.
            descricao.setWrapText(true);

            // Guarda a posição atual do exercício.
            final int posicaoAtual = i;

// Botão para subir.
            Button subir = new Button("↑");

            subir.setOnAction(event ->
                    moverExercicio(posicaoAtual, -1)
            );

// Botão para descer.
            Button descer = new Button("↓");

            descer.setOnAction(event ->
                    moverExercicio(posicaoAtual, 1)
            );
            subir.setStyle(
                    "-fx-background-color: #292929;" +
                            "-fx-text-fill: white;"
            );

            descer.setStyle(
                    "-fx-background-color: #292929;" +
                            "-fx-text-fill: white;"
            );

            // Área dos botões.
            VBox botoes = new VBox(5, subir, descer);

            // Linha do exercício.
            HBox linha = new HBox(10, descricao, botoes);

            linha.setStyle(
                    "-fx-background-color: #292929;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10;"
            );

            linha.setMaxWidth(Double.MAX_VALUE);

            painelExercicios.getChildren().add(linha);
        }
    }

    private void moverExercicio(
            int posicao,
            int movimento
    ) {

        int novaPosicao = posicao + movimento;

        // Impede sair dos limites.
        if (novaPosicao < 0 ||
                novaPosicao >= exerciciosTreino.getQuantidade()) {

            return;
        }

        // Guarda o exercício.
        ExercicioTreino exercicio =
                exerciciosTreino.selecionar(posicao);

        // Remove da posição atual.
        exerciciosTreino.apagar(posicao);

        // Insere na nova posição.
        exerciciosTreino.inserir(
                novaPosicao,
                exercicio
        );

        // Atualiza a tela.
        atualizarPainelExercicios();
    }


    @FXML
    private void criarTreino() {

        // Verifica se existe um aluno selecionado.
        if (aluno == null) {

            mostrarAlerta(
                    "Aluno não encontrado",
                    "Não foi possível identificar o aluno deste treino."
            );

            return;
        }

        // Verifica se o aluno possui um Personal responsável.
        if (aluno.getPersonalResponsavel() == null) {

            mostrarAlerta(
                    "Personal não encontrado",
                    "Este aluno não possui um Personal associado."
            );

            return;
        }

        // Verifica se o treino possui exercícios.
        if (exerciciosTreino.estaVazia()) {

            mostrarAlerta(
                    "Treino vazio",
                    "Adicione pelo menos um exercício antes de criar o treino."
            );

            return;
        }

        try {

            // Obtém o Personal responsável pelo aluno.
            Personal personal = aluno.getPersonalResponsavel();

            // Cria e registra o treino no repositório.
            Treino treino =
                    DadosAplicacao.getRepositorioTreinos()
                            .criarTreino(aluno, personal);

            // Transfere os exercícios para o treino.
            for (int i = 0;
                 i < exerciciosTreino.getQuantidade();
                 i++) {

                ExercicioTreino exercicio =
                        exerciciosTreino.selecionar(i);

                treino.adicionarExercicio(exercicio);
            }

            DadosAplicacao.salvarDados();

            // Confirma o salvamento.
            mostrarAlerta(
                    "Treino criado!",
                    "O treino foi criado e associado ao aluno "
                            + aluno.getNome()
                            + ".\n\n"
                            + "Quantidade de exercícios: "
                            + treino.getExercicios().getQuantidade()
            );

            Stage palco = (Stage) labelNomeAluno
                    .getScene()
                    .getWindow();

            palco.close();

        } catch (RuntimeException e) {

            mostrarAlerta(
                    "Erro ao criar treino",
                    e.getMessage()
            );
        }

    }
    // Método responsável por exibir mensagens na tela.
    private void mostrarAlerta(
            String titulo,
            String mensagem
    ) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }

}
