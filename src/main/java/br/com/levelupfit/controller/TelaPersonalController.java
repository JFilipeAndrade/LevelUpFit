package br.com.levelupfit.controller;

import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.model.usuario.Personal;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import br.com.levelupfit.model.exercicio.Exercicio;
import br.com.levelupfit.model.exercicio.GrupoMuscular;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.geometry.Insets;
import javafx.scene.Node;

import java.io.IOException;
import java.util.Optional;

public class TelaPersonalController {

    @FXML
    private Label labelNomePersonal;

    @FXML
    private VBox painelConteudo;

    private String grupoSelecionado = "Todos";

    private int exercicioExpandidoId = -1;

    private int exercicioEditandoId = -1;

    private TextField campoPesquisaExercicios;

    @FXML
    private Button botaoAlunos;

    @FXML
    private Button botaoExercicios;

    @FXML
    private Button botaoGeral;

    private Personal personal;

    public void configurarPersonal(Personal personal) {
        this.personal = personal;

        labelNomePersonal.setText(personal.getNome());

        mostrarAlunos();
    }


    @FXML
    private void mostrarAlunos() {

        painelConteudo.getChildren().clear();

        // Título.
        Label titulo = new Label("LISTA DE ALUNOS");

        titulo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        // Busca os alunos associados ao Personal.
        var listaAlunos = DadosAplicacao.getRepositorio()
                .getAlunosPorPersonal(personal);

        int quantidadeAlunos = listaAlunos.getQuantidade();

        // Quantidade de alunos.
        Label quantidade = new Label(
                quantidadeAlunos + " alunos"
        );

        quantidade.setStyle(
                "-fx-text-fill: #7183AE;" +
                        "-fx-font-size: 13px;"
        );

        // Botão adicionar aluno.
        Button botaoAdicionar = new Button("+ ADICIONAR ALUNO");

        botaoAdicionar.setMaxWidth(Double.MAX_VALUE);

        botaoAdicionar.setStyle(
                "-fx-background-color: #21183B;" +
                        "-fx-text-fill: #A66BFF;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 12;"
        );

        botaoAdicionar.setOnAction(
                event -> abrirSelecaoAlunos()
        );

        // Adiciona cabeçalho.
        painelConteudo.getChildren().addAll(
                titulo,
                quantidade,
                botaoAdicionar
        );

        // Percorre os alunos associados.
        for (int i = 0;
             i < listaAlunos.getQuantidade();
             i++) {

            Aluno aluno = listaAlunos.selecionar(i);

            // Nome do aluno.
            Label nomeAluno = new Label(aluno.getNome());

            nomeAluno.setStyle(
                    "-fx-text-fill: white;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;"
            );

            nomeAluno.setWrapText(true);

            // Botão abrir treino.
            Button botaoTreino = new Button("ABRIR TREINO");

            botaoTreino.setMaxWidth(Double.MAX_VALUE);

            botaoTreino.setStyle(
                    "-fx-background-color: #A66BFF;" +
                            "-fx-text-fill: #080D1E;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10;"
            );

            botaoTreino.setOnAction(
                    event -> abrirMontagemTreino(aluno)
            );

            // Botão remover.
            Button botaoRemover = new Button("REMOVER");

            botaoRemover.setMaxWidth(Double.MAX_VALUE);

            botaoRemover.setStyle(
                    "-fx-background-color: #3A2030;" +
                            "-fx-text-fill: #FF5C8A;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10;"
            );

            botaoRemover.setOnAction(event -> {

                // Confirmação.
                Alert confirmacao = new Alert(
                        Alert.AlertType.CONFIRMATION
                );

                confirmacao.setTitle("Remover aluno");
                confirmacao.setHeaderText(
                        "Deseja remover " + aluno.getNome() + "?"
                );

                confirmacao.setContentText(
                        "O aluno será desvinculado do seu perfil, " +
                                "mas o cadastro continuará existindo."
                );

                Optional<ButtonType> resposta =
                        confirmacao.showAndWait();

                // Só remove se confirmar.
                if (resposta.isPresent() &&
                        resposta.get() == ButtonType.OK) {

                    try {

                        DadosAplicacao.getRepositorio()
                                .desassociarAluno(aluno, personal);

                        // Atualiza a lista.
                        mostrarAlunos();

                    } catch (IllegalArgumentException erro) {

                        Alert alertaErro = new Alert(
                                Alert.AlertType.ERROR
                        );

                        alertaErro.setTitle("Erro ao remover aluno");
                        alertaErro.setHeaderText(null);
                        alertaErro.setContentText(
                                erro.getMessage()
                        );

                        alertaErro.showAndWait();
                    }
                }
            });

            // Área dos botões.
            VBox botoes = new VBox(
                    8,
                    botaoTreino,
                    botaoRemover
            );

            botoes.setPrefWidth(125);

            // Card do aluno.
            HBox cardAluno = new HBox(
                    12,
                    nomeAluno,
                    botoes
            );

            cardAluno.setAlignment(
                    javafx.geometry.Pos.CENTER_LEFT
            );

            HBox.setHgrow(
                    nomeAluno,
                    javafx.scene.layout.Priority.ALWAYS
            );

            cardAluno.setMaxWidth(Double.MAX_VALUE);

            cardAluno.setStyle(
                    "-fx-background-color: #20243B;" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 12;"
            );

            painelConteudo.getChildren().add(cardAluno);
        }

        // Atualiza o botão da aba.
        atualizarBotoes(botaoAlunos);
    }

    private void abrirMontagemTreino(Aluno aluno) {
        try {
            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/MontagemTreinoView.fxml"
                    )
            );

            Scene cena = new Scene(carregador.load(), 360, 800);

            MontagemTreinoController controller = carregador.getController();
            controller.configurarAluno(aluno);

            Stage palco = new Stage();

            palco.setTitle("Montagem de Treino");
            palco.setScene(cena);

            palco.setWidth(360);
            palco.setHeight(800);

            palco.setResizable(false);

            palco.show();

        } catch (IOException e) {
            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("Não foi possível abrir a montagem do treino.");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void mostrarExercicios() {

        painelConteudo.getChildren().clear();

        Label titulo = new Label("EXERCÍCIOS");

        titulo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        Label quantidade = new Label(
                DadosAplicacao.getRepositorioExercicios()
                        .getQuantidade() + " cadastrados"
        );

        quantidade.setStyle("-fx-text-fill: #7183AE;");

        campoPesquisaExercicios = new TextField();

        campoPesquisaExercicios.setPromptText(
                "Pesquisar exercício..."
        );

        campoPesquisaExercicios.setStyle(
                "-fx-background-color: #20243B;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: #7183AE;" +
                        "-fx-background-radius: 10;"
        );

        campoPesquisaExercicios.textProperty().addListener(
                (observable, antigo, novo) -> atualizarListaExercicios()
        );

        Button botaoAdicionar = new Button("+");

        botaoAdicionar.setStyle(
                "-fx-background-color: #A66BFF;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-min-width: 45;" +
                        "-fx-min-height: 40;"
        );

        botaoAdicionar.setOnAction(
                evento -> abrirCadastroExercicio()
        );

        HBox barraPesquisa = new HBox(
                8,
                campoPesquisaExercicios,
                botaoAdicionar
        );

        HBox.setHgrow(
                campoPesquisaExercicios,
                Priority.ALWAYS
        );

        Label mensagem = new Label(
                "Selecione um grupo muscular para filtrar."
        );

        mensagem.setStyle(
                "-fx-text-fill: #7183AE;"
        );

        painelConteudo.getChildren().addAll(
                titulo,
                quantidade,
                barraPesquisa,
                mensagem
        );

        mostrarFiltrosMusculares();

        atualizarListaExercicios();

        atualizarBotoes(botaoExercicios);
    }


    private void atualizarListaExercicios() {

        // Remove os cards antigos, mantendo os componentes
        // da parte superior da biblioteca.
        while (painelConteudo.getChildren().size() > 5) {
            painelConteudo.getChildren().remove(5);
        }

        String pesquisa = "";

        if (campoPesquisaExercicios != null) {
            pesquisa = campoPesquisaExercicios.getText()
                    .trim()
                    .toLowerCase();
        }

        for (int i = 0; i < DadosAplicacao
                .getRepositorioExercicios()
                .getQuantidade(); i++) {

            Exercicio exercicio = DadosAplicacao
                    .getRepositorioExercicios()
                    .getExercicios()
                    .selecionar(i);

            boolean correspondePesquisa = exercicio
                    .getNome()
                    .toLowerCase()
                    .contains(pesquisa);

            boolean correspondeGrupo =
                    grupoSelecionado.equals("Todos")
                            || exercicio.getGrupoMuscular()
                            .equalsIgnoreCase(grupoSelecionado);

            if (correspondePesquisa && correspondeGrupo) {

                Label nomeExercicio = new Label(
                        exercicio.getNome()
                );

                nomeExercicio.setStyle(
                        "-fx-text-fill: white;" +
                                "-fx-font-size: 14px;" +
                                "-fx-font-weight: bold;"
                );

                Label grupoMuscular = new Label(
                        exercicio.getGrupoMuscular()
                );

                grupoMuscular.setStyle(
                        "-fx-text-fill: #7183AE;" +
                                "-fx-font-size: 12px;"
                );

                Label equipamento = new Label(
                        "Equipamento: " + exercicio.getEquipamento()
                );

                equipamento.setStyle(
                        "-fx-text-fill: #7183AE;" +
                                "-fx-font-size: 12px;"
                );



                VBox cardExercicio;

                if (exercicioExpandidoId == exercicio.getId()) {

                    // CARD EXPANDIDO

                    if (exercicioEditandoId == exercicio.getId()) {

                        // MODO DE EDIÇÃO

                        TextField campoNome = new TextField(exercicio.getNome());

                        ComboBox<String> comboGrupo = new ComboBox<>();
                        comboGrupo.getItems().addAll(GrupoMuscular.getGrupos());
                        comboGrupo.setValue(exercicio.getGrupoMuscular());

                        TextField campoEquipamento =
                                new TextField(exercicio.getEquipamento());

                        TextArea campoDescricao =
                                new TextArea(exercicio.getDescricao());

                        campoDescricao.setWrapText(true);
                        campoDescricao.setPrefRowCount(4);

                        Button botaoSalvar = new Button("SALVAR");
                        Button botaoCancelar = new Button("CANCELAR");

                        botaoSalvar.setStyle(
                                "-fx-background-color: #21183B;" +
                                        "-fx-text-fill: #A66BFF;" +
                                        "-fx-background-radius: 10;"
                        );

                        botaoCancelar.setStyle(
                                "-fx-background-color: #30354F;" +
                                        "-fx-text-fill: #FFFFFF;" +
                                        "-fx-background-radius: 10;"
                        );

                        // SALVAR
                        botaoSalvar.setOnMouseClicked(evento -> {

                            evento.consume();

                            String nome = campoNome.getText().trim();
                            String grupo = comboGrupo.getValue();
                            String equipamentoAtual =
                                    campoEquipamento.getText().trim();
                            String descricaoAtual =
                                    campoDescricao.getText().trim();

                            if (nome.isEmpty()
                                    || grupo == null
                                    || equipamentoAtual.isEmpty()
                                    || descricaoAtual.isEmpty()) {

                                Alert alerta = new Alert(Alert.AlertType.WARNING);
                                alerta.setTitle("Atenção");
                                alerta.setHeaderText("Campos obrigatórios");
                                alerta.setContentText(
                                        "Preencha todos os campos antes de salvar."
                                );
                                alerta.showAndWait();

                                return;
                            }

                            try {

                                DadosAplicacao.getRepositorioExercicios()
                                        .atualizarExercicio(
                                                exercicio.getId(),
                                                nome,
                                                grupo,
                                                equipamentoAtual,
                                                descricaoAtual
                                        );

                                exercicioEditandoId = -1;

                                atualizarListaExercicios();


                            } catch (IllegalArgumentException erro) {

                                Alert alerta = new Alert(Alert.AlertType.ERROR);
                                alerta.setTitle("Erro");
                                alerta.setHeaderText("Não foi possível atualizar");
                                alerta.setContentText(erro.getMessage());
                                alerta.showAndWait();
                            }
                        });

                        // CANCELAR
                        botaoCancelar.setOnMouseClicked(evento -> {

                            evento.consume();

                            exercicioEditandoId = -1;

                            atualizarListaExercicios();
                        });

                        cardExercicio = new VBox(
                                8,
                                campoNome,
                                comboGrupo,
                                campoEquipamento,
                                campoDescricao,
                                botaoSalvar,
                                botaoCancelar
                        );

                    } else {

                        // MODO DE VISUALIZAÇÃO

                        Label descricaoExercicio = new Label(
                                "DESCRIÇÃO\n" + exercicio.getDescricao()
                        );

                        descricaoExercicio.setStyle(
                                "-fx-text-fill: #7183AE;" +
                                        "-fx-font-size: 12px;" +
                                        "-fx-wrap-text: true;"
                        );

                        Button botaoEditar = new Button("EDITAR");

                        botaoEditar.setStyle(
                                "-fx-background-color: #21183B;" +
                                        "-fx-text-fill: #A66BFF;" +
                                        "-fx-background-radius: 10;"
                        );

                        Button botaoExcluir = new Button("EXCLUIR");

                        botaoExcluir.setStyle(
                                "-fx-background-color: #3B2028;" +
                                        "-fx-text-fill: #FF6B7A;" +
                                        "-fx-background-radius: 10;"
                        );

                        // EDITAR
                        botaoEditar.setOnMouseClicked(evento -> {

                            evento.consume();

                            exercicioEditandoId = exercicio.getId();

                            atualizarListaExercicios();
                        });

                        // EXCLUIR
                        botaoExcluir.setOnMouseClicked(evento -> {

                            evento.consume();


                            Alert confirmacao = new Alert(
                                    Alert.AlertType.CONFIRMATION
                            );

                            confirmacao.setTitle("Excluir exercício");

                            confirmacao.setHeaderText(
                                    "Deseja excluir este exercício?"
                            );

                            confirmacao.setContentText(
                                    "Exercício: " + exercicio.getNome() +
                                            "\n\nEssa ação não poderá ser desfeita."
                            );

                            ButtonType botaoSim = new ButtonType("EXCLUIR");
                            ButtonType botaoNao = new ButtonType("CANCELAR");

                            confirmacao.getButtonTypes().setAll(
                                    botaoSim,
                                    botaoNao
                            );

                            confirmacao.showAndWait().ifPresent(resposta -> {

                                if (resposta == botaoSim) {

                                    try {

                                        DadosAplicacao
                                                .getRepositorioExercicios()
                                                .excluirExercicio(
                                                        exercicio.getId()
                                                );

                                        exercicioExpandidoId = -1;
                                        exercicioEditandoId = -1;

                                        atualizarListaExercicios();

                                        Label quantidadeAtualizada =
                                                (Label) painelConteudo
                                                        .getChildren()
                                                        .get(1);

                                        quantidadeAtualizada.setText(
                                                DadosAplicacao
                                                        .getRepositorioExercicios()
                                                        .getQuantidade()
                                                        + " cadastrados"
                                        );

                                        Alert sucesso = new Alert(
                                                Alert.AlertType.INFORMATION
                                        );

                                        sucesso.setTitle("Sucesso");

                                        sucesso.setHeaderText(
                                                "Exercício excluído"
                                        );

                                        sucesso.setContentText(
                                                "O exercício foi removido."
                                        );

                                        sucesso.showAndWait();

                                    } catch (IllegalArgumentException erro) {

                                        Alert alerta = new Alert(
                                                Alert.AlertType.ERROR
                                        );

                                        alerta.setTitle("Erro");

                                        alerta.setHeaderText(
                                                "Não foi possível excluir"
                                        );

                                        alerta.setContentText(
                                                erro.getMessage()
                                        );

                                        alerta.showAndWait();
                                    }
                                }
                            });
                        });

                        HBox botoesExercicio = new HBox(
                                8,
                                botaoEditar,
                                botaoExcluir
                        );

                        cardExercicio = new VBox(
                                8,
                                nomeExercicio,
                                grupoMuscular,
                                equipamento,
                                descricaoExercicio,
                                botoesExercicio
                        );

                    }

                } else {

                    // CARD RECOLHIDO

                    cardExercicio = new VBox(
                            5,
                            nomeExercicio,
                            grupoMuscular,
                            equipamento
                    );
                }

                cardExercicio.setPadding(new Insets(12));

                cardExercicio.setStyle(
                        "-fx-background-color: #20243B;" +
                                "-fx-background-radius: 10;"
                );

// CLIQUE NO CARD
                cardExercicio.setOnMouseClicked(evento -> {

                    // Se estiver editando, não recolhe o card
                    if (exercicioEditandoId == exercicio.getId()) {
                        return;
                    }

                    if (exercicioExpandidoId == exercicio.getId()) {

                        exercicioExpandidoId = -1;

                    } else {

                        exercicioExpandidoId = exercicio.getId();
                    }

                    exercicioEditandoId = -1;

                    atualizarListaExercicios();
                });

                painelConteudo.getChildren().add(cardExercicio);

            }
        }
    }


    @FXML
    private void abrirCadastroExercicio() {

        try {

            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/CadastroExercicioView.fxml"
                    )
            );

            Scene cena = new Scene(
                    carregador.load(),
                    360,
                    800
            );

            Stage palco = new Stage();

            palco.setTitle("LevelUpFit - Cadastro de Exercício");
            palco.setScene(cena);
            palco.show();

        } catch (IOException e) {

            Alert alerta = new Alert(
                    Alert.AlertType.ERROR
            );

            alerta.setTitle("Erro");
            alerta.setHeaderText("Não foi possível abrir o cadastro.");
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();

            e.printStackTrace();
        }
    }


    private void mostrarFiltrosMusculares() {

        HBox filtros = new HBox(8);

        Button todos = new Button("TODOS");

        todos.setOnAction(evento -> {
            grupoSelecionado = "Todos";
            atualizarEstiloFiltros();
            atualizarListaExercicios();
        });

        todos.setStyle(
                "-fx-background-color: #21183B;" +
                        "-fx-text-fill: #A66BFF;" +
                        "-fx-background-radius: 10;"
        );

        filtros.getChildren().add(todos);

        for (String grupo : GrupoMuscular.getGrupos()) {

            Button botaoGrupo = new Button(
                    grupo.toUpperCase()
            );

            botaoGrupo.setStyle(
                    "-fx-background-color: #10172B;" +
                            "-fx-text-fill: #7183AE;" +
                            "-fx-background-radius: 10;"
            );

            botaoGrupo.setOnAction(evento -> {
                grupoSelecionado = grupo;
                atualizarEstiloFiltros();
                atualizarListaExercicios();
            });

            filtros.getChildren().add(botaoGrupo);
        }

        ScrollPane rolagemFiltros = new ScrollPane(filtros);

        rolagemFiltros.setFitToHeight(true);
        rolagemFiltros.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );
        rolagemFiltros.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        rolagemFiltros.setPrefHeight(50);
        rolagemFiltros.setMinHeight(50);
        rolagemFiltros.setMaxHeight(50);

        rolagemFiltros.setStyle(
                "-fx-background: #080D1E;" +
                        "-fx-background-color: #080D1E;" +
                        "-fx-border-color: transparent;"
        );

        painelConteudo.getChildren().add(
                rolagemFiltros
        );

        atualizarEstiloFiltros();
    }


    private void atualizarEstiloFiltros() {

        for (Node node : painelConteudo.getChildren()) {

            if (node instanceof ScrollPane) {

                ScrollPane scroll = (ScrollPane) node;

                if (scroll.getContent() instanceof HBox) {

                    HBox filtros = (HBox) scroll.getContent();

                    for (Node item : filtros.getChildren()) {

                        if (item instanceof Button) {

                            Button botao = (Button) item;

                            String grupoBotao = botao.getText();

                            boolean selecionado;

                            if (grupoBotao.equalsIgnoreCase("TODOS")) {

                                selecionado = grupoSelecionado.equals("Todos");

                            } else {

                                selecionado = grupoSelecionado.equalsIgnoreCase(grupoBotao);
                            }

                            if (selecionado) {

                                botao.setStyle(
                                        "-fx-background-color: #21183B;" +
                                                "-fx-text-fill: #A66BFF;" +
                                                "-fx-background-radius: 10;"
                                );

                            } else {

                                botao.setStyle(
                                        "-fx-background-color: #10172B;" +
                                                "-fx-text-fill: #7183AE;" +
                                                "-fx-background-radius: 10;"
                                );
                            }
                        }
                    }
                }
            }
        }
    }

    @FXML
    private void mostrarGeral() {

        painelConteudo.getChildren().clear();

        Label titulo = new Label("VISÃO GERAL DO BANCO");

        titulo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        // 1. Alunos associados ao personal conectado
        int quantidadeAlunos = DadosAplicacao.getRepositorio()
                .getAlunosPorPersonal(personal)
                .getQuantidade();

        VBox alunos = new VBox(8);

        Label tituloAlunos = new Label("ALUNOS");
        Label quantidadeAlunosLabel =
                new Label(String.valueOf(quantidadeAlunos));
        Label dicaAlunos = new Label("Clique para ver os alunos");

        tituloAlunos.setStyle(
                "-fx-text-fill: #37E7D4;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        quantidadeAlunosLabel.setStyle(
                "-fx-text-fill: #37E7D4;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        dicaAlunos.setStyle(
                "-fx-text-fill: #7183AE;" +
                        "-fx-font-size: 12px;"
        );

        alunos.getChildren().addAll(
                tituloAlunos,
                quantidadeAlunosLabel,
                dicaAlunos
        );

        alunos.setStyle(estiloCard());

        alunos.setOnMouseClicked(evento -> mostrarDetalhesAlunos());

        // 2. Total de exercícios cadastrados
        int quantidadeExercicios = DadosAplicacao
                .getRepositorioExercicios()
                .getQuantidade();

        Label exercicios = new Label(
                "EXERCÍCIOS\n" + quantidadeExercicios
        );

        // 3. Total de treinos criados
        int quantidadeTreinos = DadosAplicacao
                .getRepositorioTreinos()
                .getQuantidade();

        Label treinos = new Label(
                "TREINOS\n" + quantidadeTreinos
        );

        // 4. Grupos musculares distintos usados nos exercícios
        var repositorioExercicios = DadosAplicacao
                .getRepositorioExercicios();

        java.util.Set<String> gruposMusculares =
                new java.util.HashSet<>();

        for (int i = 0;
             i < repositorioExercicios.getQuantidade();
             i++) {

            Exercicio exercicio = repositorioExercicios
                    .getExercicios()
                    .selecionar(i);

            gruposMusculares.add(
                    exercicio.getGrupoMuscular().trim().toLowerCase()
            );
        }

        Label musculos = new Label(
                "GRUPOS MUSCULARES\n" + gruposMusculares.size()
        );

        exercicios.setStyle(estiloCard());
        treinos.setStyle(estiloCard());
        musculos.setStyle(estiloCard());

        Button botaoExcluirConta = new Button("EXCLUIR CONTA");
        botaoExcluirConta.setStyle(
                "-fx-background-color: #3B2028;" +
                "-fx-text-fill: #FF7188;" +
                "-fx-border-color: #8F3549;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 7 12 7 12;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );
        botaoExcluirConta.setOnAction(evento -> excluirConta());

        HBox areaExcluirConta = new HBox(botaoExcluirConta);
        areaExcluirConta.setAlignment(javafx.geometry.Pos.CENTER);
        areaExcluirConta.setPadding(new Insets(4, 0, 8, 0));

        painelConteudo.getChildren().addAll(
                titulo,
                alunos,
                exercicios,
                treinos,
                musculos,
                areaExcluirConta
        );

        atualizarBotoes(botaoGeral);
    }

    private void excluirConta() {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir conta");
        confirmacao.setHeaderText("Deseja excluir sua conta de Personal?");
        confirmacao.setContentText(
                "Sua conta será removida. Os alunos continuarão cadastrados, " +
                "mas serão desvinculados. Os treinos deste Personal serão removidos. " +
                "Os exercícios cadastrados serão preservados. Esta ação não pode ser desfeita."
        );

        ButtonType excluir = new ButtonType("EXCLUIR CONTA", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelar = new ButtonType("CANCELAR", ButtonBar.ButtonData.CANCEL_CLOSE);
        confirmacao.getButtonTypes().setAll(excluir, cancelar);

        Optional<ButtonType> resposta = confirmacao.showAndWait();
        if (resposta.isEmpty() || resposta.get() != excluir) {
            return;
        }

        try {
            DadosAplicacao.getRepositorioTreinos()
                    .excluirTreinosPorPersonal(personal);
            DadosAplicacao.getRepositorio().excluirPersonal(personal);
            DadosAplicacao.salvarDados();

            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource("/br/com/levelupfit/view/LoginView.fxml")
            );
            Scene cena = new Scene(carregador.load(), 360, 800);
            Stage palco = (Stage) painelConteudo.getScene().getWindow();
            palco.setScene(cena);

        } catch (IOException | RuntimeException erro) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro ao excluir conta");
            alerta.setHeaderText("Não foi possível concluir a exclusão.");
            alerta.setContentText(erro.getMessage());
            alerta.showAndWait();
        }
    }

    private void mostrarDetalhesAlunos() {

        painelConteudo.getChildren().clear();

        Label titulo = new Label("ALUNOS ASSOCIADOS");

        titulo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        Button voltar = new Button("← VOLTAR");

        voltar.setStyle(
                "-fx-background-color: #21183B;" +
                        "-fx-text-fill: #A66BFF;" +
                        "-fx-background-radius: 10;"
        );

        voltar.setOnAction(evento -> mostrarGeral());

        var listaAlunos = DadosAplicacao.getRepositorio()
                .getAlunosPorPersonal(personal);

        painelConteudo.getChildren().addAll(titulo, voltar);

        if (listaAlunos.estaVazia()) {
            Label vazio = new Label(
                    "Você ainda não possui alunos associados."
            );

            vazio.setStyle("-fx-text-fill: #7183AE;");

            painelConteudo.getChildren().add(vazio);
        }

        for (int i = 0; i < listaAlunos.getQuantidade(); i++) {

            Aluno aluno = listaAlunos.selecionar(i);

            Label nome = new Label(aluno.getNome());
            Label idade = new Label("Idade: " + aluno.getIdade());
            Label peso = new Label("Peso: " + aluno.getPeso() + " kg");
            Label altura = new Label("Altura: " + aluno.getAltura() + " m");
            Label genero = new Label("Gênero: " + aluno.getGenero());
            Label objetivo = new Label(
                    "Objetivo principal: " + aluno.getObjetivo()
            );

            nome.setStyle(
                    "-fx-text-fill: #37E7D4;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-weight: bold;"
            );

            String estiloTexto = "-fx-text-fill: white; -fx-font-size: 13px;";

            idade.setStyle(estiloTexto);
            peso.setStyle(estiloTexto);
            altura.setStyle(estiloTexto);
            genero.setStyle(estiloTexto);
            objetivo.setStyle(estiloTexto);

            objetivo.setWrapText(true);

            VBox card = new VBox(
                    8, nome, idade, peso, altura, genero, objetivo
            );

            card.setStyle(estiloCard());

            painelConteudo.getChildren().add(card);
        }

        atualizarBotoes(botaoGeral);
    }


    private String estiloCard() {

        return "-fx-text-fill: #37E7D4;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-color: #20243B;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 20;" +
                "-fx-max-width: infinity;";
    }

    private void atualizarBotoes(Button selecionado) {

        Button[] botoes = {
                botaoAlunos,
                botaoExercicios,
                botaoGeral
        };

        for (Button botao : botoes) {

            botao.setStyle(
                    "-fx-background-color: #10172B;" +
                            "-fx-text-fill: #7183AE;" +
                            "-fx-background-radius: 10;"
            );
        }

        selecionado.setStyle(
                "-fx-background-color: #21183B;" +
                        "-fx-text-fill: #A66BFF;" +
                        "-fx-background-radius: 10;"
        );
    }

    @FXML
    private void sair() throws IOException {

        FXMLLoader carregador = new FXMLLoader(
                getClass().getResource(
                        "/br/com/levelupfit/view/LoginView.fxml"
                )
        );

        Scene cena = new Scene(
                carregador.load(),
                360,
                800
        );

        Stage palco = (Stage) painelConteudo
                .getScene()
                .getWindow();

        palco.setScene(cena);
    }



    private void abrirSelecaoAlunos() {

        var alunosDisponiveis = DadosAplicacao.getRepositorio()
                .getAlunosSemPersonal();

        if (alunosDisponiveis.getQuantidade() == 0) {

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            alerta.setTitle("Adicionar aluno");
            alerta.setHeaderText("Nenhum aluno disponível");
            alerta.setContentText(
                    "Todos os alunos cadastrados já possuem Personal."
            );

            alerta.showAndWait();

            return;
        }

        Dialog<Void> dialog = new Dialog<>();

        dialog.setTitle("LevelUpFit - Adicionar aluno");

        VBox conteudo = new VBox(12);
        conteudo.setPadding(new Insets(20));
        conteudo.setStyle("-fx-background-color: #080D1E;");

        Label titulo = new Label("ADICIONAR ALUNO");

        titulo.setStyle(
                "-fx-text-fill: #A66BFF;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;"
        );

        Label subtitulo = new Label(
                "Selecione um aluno para associar ao seu perfil."
        );

        subtitulo.setWrapText(true);

        subtitulo.setStyle(
                "-fx-text-fill: #7183AE;" +
                        "-fx-font-size: 13px;"
        );

        VBox listaAlunos = new VBox(10);

        for (int i = 0;
             i < alunosDisponiveis.getQuantidade();
             i++) {

            Aluno aluno = alunosDisponiveis.selecionar(i);

            Button botaoAluno = new Button(
                    aluno.getNome() + "    +"
            );

            botaoAluno.setMaxWidth(Double.MAX_VALUE);

            botaoAluno.setStyle(
                    "-fx-background-color: #20243B;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 12;" +
                            "-fx-alignment: CENTER_LEFT;"
            );

            botaoAluno.setOnAction(event -> {

                try {

                    DadosAplicacao.getRepositorio()
                            .associarAluno(aluno, personal);

                    dialog.close();

                    mostrarAlunos();

                } catch (IllegalArgumentException erro) {

                    Alert alertaErro = new Alert(
                            Alert.AlertType.ERROR
                    );

                    alertaErro.setTitle("Erro");
                    alertaErro.setHeaderText(
                            "Não foi possível adicionar o aluno"
                    );

                    alertaErro.setContentText(erro.getMessage());

                    alertaErro.showAndWait();
                }
            });

            listaAlunos.getChildren().add(botaoAluno);
        }

        ScrollPane scroll = new ScrollPane(listaAlunos);

        scroll.setFitToWidth(true);
        scroll.setPrefHeight(350);

        scroll.setStyle(
                "-fx-background: #080D1E;" +
                        "-fx-background-color: #080D1E;" +
                        "-fx-border-color: transparent;"
        );

        conteudo.getChildren().addAll(
                titulo,
                subtitulo,
                scroll
        );

        dialog.getDialogPane().setContent(conteudo);

        dialog.getDialogPane().getButtonTypes().add(
                ButtonType.CLOSE
        );

        dialog.getDialogPane().setStyle(
                "-fx-background-color: #080D1E;"
        );

        dialog.showAndWait();
    }
}
