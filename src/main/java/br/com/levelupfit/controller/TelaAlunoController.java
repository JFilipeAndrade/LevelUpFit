package br.com.levelupfit.controller;

import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.exercicio.ExercicioTreino;
import br.com.levelupfit.model.treino.Treino;
import br.com.levelupfit.model.usuario.Aluno;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ButtonType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextFormatter;
import java.util.function.UnaryOperator;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import br.com.levelupfit.model.treino.RegistroTreino;
import br.com.levelupfit.model.treino.ExercicioRealizado;
import java.time.DayOfWeek;
import java.util.LinkedHashMap;
import java.util.Map;

public class TelaAlunoController {

    private static final int META_POR_NIVEL = 50;

    @FXML private Label labelData;
    @FXML private Label labelSaudacao;
    @FXML private Label labelNivel;
    @FXML private Label labelExerciciosConcluidos;
    @FXML private Label labelMeta;
    @FXML private Label labelGenero;
    @FXML private Label labelIdade;
    @FXML private Label labelPeso;
    @FXML private Label labelAltura;
    @FXML private Label labelObjetivo;
    @FXML private javafx.scene.control.ProgressBar barraProgresso;
    @FXML private VBox painelConteudo;
    @FXML private Button botaoTreinos;
    @FXML private Button botaoHistorico;
    @FXML private Button botaoSair;
    @FXML private HBox painelEditor;
    @FXML private TextField campoEdicao;
    @FXML private Button botaoAtualizar;


    private String campoEmEdicao;

    private Aluno aluno;

    public void configurarAluno(Aluno aluno) {
        this.aluno = aluno;
        atualizarCabecalho();
        mostrarTreinos();
    }

    private void atualizarCabecalho() {
        if (aluno == null) return;

        Locale portugues = Locale.forLanguageTag("pt-BR");
        String data = LocalDate.now().format(
                DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM", portugues));
        labelData.setText(data.substring(0, 1).toUpperCase(portugues) + data.substring(1));
        labelSaudacao.setText("OLÁ, " + aluno.getNome().trim().toUpperCase(portugues));

        int concluidos = Math.max(0, aluno.getExerciciosConcluidos());
        int nivel = 1 + concluidos / META_POR_NIVEL;
        int progressoNivel = concluidos % META_POR_NIVEL;
        labelNivel.setText(String.valueOf(nivel));
        labelExerciciosConcluidos.setText(String.valueOf(progressoNivel));
        labelMeta.setText(progressoNivel + "/" + META_POR_NIVEL);
        barraProgresso.setProgress((double) progressoNivel / META_POR_NIVEL);

        labelGenero.setText(valorOuPadrao(aluno.getGenero(), "Gênero"));
        labelIdade.setText(aluno.getIdade() + " anos");
        labelPeso.setText(formatarNumero(aluno.getPeso()) + " kg");
        labelAltura.setText(formatarAltura(aluno.getAltura()));
        labelObjetivo.setText(valorOuPadrao(aluno.getObjetivo(), "Objetivo não informado"));
        configurarCamposEditaveis();
    }

    private void configurarCamposEditaveis() {
        labelGenero.setOnMouseClicked(e -> iniciarEdicao("genero", aluno.getGenero()));
        labelIdade.setOnMouseClicked(e -> iniciarEdicao("idade", String.valueOf(aluno.getIdade())));
        labelPeso.setOnMouseClicked(e -> iniciarEdicao("peso", String.valueOf(aluno.getPeso())));
        labelAltura.setOnMouseClicked(e -> iniciarEdicao("altura", labelAltura.getText().replace(" cm", "").trim()));
        labelObjetivo.setOnMouseClicked(e -> iniciarEdicao("objetivo", aluno.getObjetivo()));
        String estilo = "-fx-cursor: hand;";
        labelGenero.setStyle(labelGenero.getStyle() + estilo);
        labelIdade.setStyle(labelIdade.getStyle() + estilo);
        labelPeso.setStyle(labelPeso.getStyle() + estilo);
        labelAltura.setStyle(labelAltura.getStyle() + estilo);
        labelObjetivo.setStyle(labelObjetivo.getStyle() + estilo);
    }

    private void iniciarEdicao(String campo, String valorAtual) {
        campoEmEdicao = campo;

        painelEditor.getChildren().clear();

        if (campo.equals("genero") || campo.equals("objetivo")) {
            ComboBox<String> combo = new ComboBox<>();

            if (campo.equals("genero")) {
                combo.getItems().addAll(
                        "Masculino",
                        "Feminino",
                        "Outro"
                );
            } else {
                combo.getItems().addAll(
                        "Força",
                        "Emagrecer",
                        "Resistência"
                );
            }

            combo.setPromptText("Selecione uma opção");
            combo.setMaxWidth(Double.MAX_VALUE);

            if (valorAtual != null && combo.getItems().contains(valorAtual)) {
                combo.setValue(valorAtual);
            }

            HBox.setHgrow(combo, javafx.scene.layout.Priority.ALWAYS);
            painelEditor.getChildren().add(combo);

            botaoAtualizar.setOnAction(evento -> {
                String selecionado = combo.getValue();

                if (selecionado == null) {
                    return;
                }

                if (campoEmEdicao.equals("genero")) {
                    aluno.setGenero(selecionado);
                } else {
                    aluno.setObjetivo(selecionado);
                }

                DadosAplicacao.salvarDados();
                atualizarCabecalho();
                fecharEditor();
            });

        } else {
            campoEdicao = new TextField(
                    valorAtual == null ? "" : valorAtual
            );

            if (campo.equals("idade")) {
                configurarSomenteInteiros(campoEdicao);
            } else {
                configurarNumerosDecimais(campoEdicao);
            }

            painelEditor.getChildren().add(campoEdicao);

            botaoAtualizar.setOnAction(evento -> atualizarDadoAluno());
            campoEdicao.requestFocus();
            campoEdicao.selectAll();
        }

        painelEditor.getChildren().add(botaoAtualizar);
        botaoAtualizar.setText("ATUALIZAR");

        painelEditor.setVisible(true);
        painelEditor.setManaged(true);
    }

    private void configurarSomenteInteiros(TextField campo) {
        UnaryOperator<TextFormatter.Change> filtro = mudanca -> {
            String novoTexto = mudanca.getControlNewText();

            if (novoTexto.matches("\\d*")) {
                return mudanca;
            }

            return null;
        };

        campo.setTextFormatter(new TextFormatter<>(filtro));
    }

    private void configurarNumerosDecimais(TextField campo) {
        UnaryOperator<TextFormatter.Change> filtro = mudanca -> {
            String novoTexto = mudanca.getControlNewText();

            if (novoTexto.matches("\\d*([.,]\\d*)?")) {
                return mudanca;
            }

            return null;
        };

        campo.setTextFormatter(new TextFormatter<>(filtro));
    }

    private void fecharEditor() {
        painelEditor.setVisible(false);
        painelEditor.setManaged(false);
        campoEmEdicao = null;
        painelEditor.getChildren().clear();
    }

    @FXML
    private void atualizarDadoAluno() {
        if (aluno == null || campoEmEdicao == null) return;
        String valor = campoEdicao.getText() == null ? "" : campoEdicao.getText().trim();
        if (valor.isEmpty()) return;
        try {
            switch (campoEmEdicao) {
                case "genero" -> aluno.setGenero(valor);
                case "objetivo" -> aluno.setObjetivo(valor);
                case "idade" -> {
                    int idade = Integer.parseInt(valor);
                    if (idade < 1 || idade > 120) return;
                    aluno.setIdade(idade);
                }
                case "peso" -> {
                    double peso = Double.parseDouble(valor.replace(',', '.'));
                    if (peso <= 0 || peso > 500) return;
                    aluno.setPeso(peso);
                }
                case "altura" -> {
                    double altura = Double.parseDouble(valor.replace(',', '.'));
                    if (altura <= 0 || altura > 300) return;
                    // A tela apresenta cm; o modelo guarda a altura em cm.
                    aluno.setAltura(altura);
                }
                default -> { return; }
            }
            DadosAplicacao.salvarDados();
            atualizarCabecalho();
            fecharEditor();
        } catch (NumberFormatException ignorado) {
            // Mantém o editor aberto para o aluno corrigir o valor, sem alerta.
        }
    }

    @FXML
    private void sair() {
        try {
            FXMLLoader carregador = new FXMLLoader(getClass().getResource(
                    "/br/com/levelupfit/view/LoginView.fxml"));
            Scene cena = new Scene(carregador.load(), 360, 800);
            Stage palco = (Stage) painelConteudo.getScene().getWindow();
            palco.setScene(cena);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void excluirConta() {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir conta");
        confirmacao.setHeaderText("Deseja excluir sua conta?");
        confirmacao.setContentText("Se confirmar, seus dados serão apagados e você será desvinculado do personal. Esta ação não pode ser desfeita.");
        ButtonType excluir = new ButtonType("EXCLUIR");
        ButtonType cancelar = new ButtonType("CANCELAR");
        confirmacao.getButtonTypes().setAll(excluir, cancelar);
        if (confirmacao.showAndWait().orElse(cancelar) != excluir) return;
        DadosAplicacao.getRepositorio().excluirAluno(aluno);
        DadosAplicacao.getRepositorioTreinos().excluirTreinosPorAluno(aluno);
        sair();
    }

    @FXML
    private void mostrarTreinos() {
        definirAbaAtiva(true);
        painelConteudo.getChildren().clear();

        Label titulo = criarTitulo("MEUS TREINOS");
        Label subtitulo = criarTexto("Treinos montados pelo seu personal.");
        painelConteudo.getChildren().addAll(titulo, subtitulo);

        ListaDinamica<Treino> treinos = DadosAplicacao.getRepositorioTreinos()
                .getTreinosPorAluno(aluno);

        if (treinos.estaVazia()) {
            VBox vazio = criarCard();
            Label mensagem = criarTexto("Você ainda não tem treinos associados.");
            Label detalhe = criarTexto("Quando seu personal montar um treino para você, ele aparecerá aqui.");
            detalhe.setWrapText(true);
            vazio.getChildren().addAll(mensagem, detalhe);
            painelConteudo.getChildren().add(vazio);
            return;
        }

        int treinosPendentes = 0;

        for (int i = 0; i < treinos.getQuantidade(); i++) {
            Treino treino = treinos.selecionar(i);

            if (!aluno.treinoFoiConcluido(treino.getId())) {
                painelConteudo.getChildren().add(criarCardTreino(treino));
                treinosPendentes++;
            }
        }

        if (treinosPendentes == 0) {
            VBox vazio = criarCard();

            Label mensagem = criarTexto("Todos os seus treinos foram concluídos!");
            Label detalhe = criarTexto(
                    "Quando seu personal montar um novo treino, ele aparecerá aqui."
            );
            detalhe.setWrapText(true);

            vazio.getChildren().addAll(mensagem, detalhe);
            painelConteudo.getChildren().add(vazio);
        }
    }

    private VBox criarCardTreino(Treino treino) {
        VBox card = criarCard();

        Label titulo = criarTitulo("TREINO " + treino.getId());

        String nomePersonal = treino.getPersonal() == null
                ? "Personal não disponível"
                : treino.getPersonal().getNome();

        Label personal = criarTexto("Montado por: " + nomePersonal);

        int quantidadeExercicios = treino.getExercicios().getQuantidade();
        Label quantidade = criarTexto(
                quantidadeExercicios + (quantidadeExercicios == 1
                        ? " exercício"
                        : " exercícios")
        );

        // Reúne os grupos musculares sem repetir nomes.
        StringBuilder grupos = new StringBuilder();

        for (int i = 0; i < quantidadeExercicios; i++) {
            ExercicioTreino item = treino.getExercicios().selecionar(i);

            String grupo = item.getExercicio().getGrupoMuscular().toString();

            // Evita adicionar um grupo que já esteja na lista.
            boolean jaAdicionado = false;

            String[] gruposAdicionados = grupos.toString().split(" - ");

            for (String grupoAdicionado : gruposAdicionados) {
                if (grupoAdicionado.equalsIgnoreCase(grupo)) {
                    jaAdicionado = true;
                    break;
                }
            }

            if (!jaAdicionado) {
                if (grupos.length() > 0) {
                    grupos.append(" - ");
                }

                grupos.append(grupo);
            }
        }

        Label gruposMusculares = criarTexto(
                grupos.length() > 0
                        ? grupos.toString()
                        : "Nenhum grupo muscular informado"
        );
        gruposMusculares.setWrapText(true);

        card.getChildren().addAll(
                titulo,
                personal,
                quantidade,
                gruposMusculares
        );

        Button comecar = new Button("COMEÇAR TREINO");
        comecar.setMaxWidth(Double.MAX_VALUE);
        comecar.setStyle(
                "-fx-background-color: #A66BFF; " +
                        "-fx-text-fill: #080D1E; " +
                        "-fx-font-weight: bold; " +
                        "-fx-background-radius: 8; " +
                        "-fx-padding: 11;"
        );

        comecar.setOnAction(event -> abrirExecucaoTreino(treino));

        card.getChildren().add(comecar);

        return card;
    }
    private void abrirExecucaoTreino(Treino treino) {
        try {
            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/ExecucaoTreinoView.fxml"
                    )
            );

            Parent raiz = carregador.load();

            ExecucaoTreinoController controlador = carregador.getController();
            controlador.configurarTreino(treino, aluno);

            Stage palco = (Stage) painelConteudo.getScene().getWindow();
            palco.setScene(new Scene(raiz, 360, 800));

        } catch (IOException e) {
            e.printStackTrace();

            mostrarAviso(
                    "Erro",
                    "Não foi possível abrir a tela de execução do treino."
            );
        }
    }


    @FXML
    private void mostrarHistorico() {
        definirAbaAtiva(false);
        painelConteudo.getChildren().clear();

        painelConteudo.getChildren().add(
                criarTitulo("📊 MEU HISTÓRICO")
        );

        Label subtitulo = criarTexto(
                "💜 Acompanhe sua evolução e celebre cada conquista!"
        );
        subtitulo.setWrapText(true);
        painelConteudo.getChildren().add(subtitulo);

        ListaDinamica<RegistroTreino> historico =
                aluno.getHistoricoTreinos();

        LocalDate hoje = LocalDate.now();
        LocalDate inicioSemana =
                hoje.with(DayOfWeek.MONDAY);
        LocalDate fimSemana =
                inicioSemana.plusDays(6);

        DateTimeFormatter formatoData =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // 1. Volume semanal: quantidade de exercícios registrados por dia.
        VBox cardSemana = criarCard();
        cardSemana.setStyle(
                "-fx-background-color: #20243B;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #A66BFF;" +
                        "-fx-border-radius: 14;" +
                        "-fx-padding: 14;"
        );

        Label tituloSemana = criarTexto("📅 VOLUME SEMANAL");
        tituloSemana.setStyle(
                "-fx-text-fill: #C9A4FF;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;"
        );
        cardSemana.getChildren().add(tituloSemana);

        int[] exerciciosPorDia = new int[7];

        for (int i = 0; i < historico.getQuantidade(); i++) {
            RegistroTreino registro = historico.selecionar(i);

            if (registro == null ||
                    registro.getDataRealizacao() == null) {
                continue;
            }

            LocalDate data = registro.getDataRealizacao();

            if (!data.isBefore(inicioSemana)
                    && !data.isAfter(fimSemana)) {
                int indice = data.getDayOfWeek().getValue() - 1;
                ListaDinamica<ExercicioRealizado> exercicios =
                        registro.getExercicios();

                if (exercicios != null) {
                    exerciciosPorDia[indice] +=
                            exercicios.getQuantidade();
                }
            }
        }

        String[] dias = {
                "SEG", "TER", "QUA", "QUI", "SEX", "SÁB", "DOM"
        };

        int maior = 1;
        for (int valor : exerciciosPorDia) {
            if (valor > maior) {
                maior = valor;
            }
        }

        javafx.scene.layout.HBox grafico =
                new javafx.scene.layout.HBox(8);
        grafico.setAlignment(javafx.geometry.Pos.BOTTOM_CENTER);
        grafico.setPadding(new javafx.geometry.Insets(12, 0, 4, 0));

        for (int i = 0; i < 7; i++) {
            final int valor = exerciciosPorDia[i];

            VBox coluna = new VBox(6);
            coluna.setAlignment(javafx.geometry.Pos.BOTTOM_CENTER);
            coluna.setPrefWidth(36);

            Label quantidade = criarTexto(String.valueOf(valor));
            quantidade.setStyle(
                    "-fx-text-fill: #FFFFFF;" +
                            "-fx-font-size: 11px;"
            );

            javafx.scene.shape.Rectangle barra =
                    new javafx.scene.shape.Rectangle(
                            22, Math.max(5, 75.0 * valor / maior)
                    );
            barra.setArcWidth(8);
            barra.setArcHeight(8);
            barra.setFill(
                    i == hoje.getDayOfWeek().getValue() - 1
                            ? javafx.scene.paint.Color.web("#37E7D4")
                            : javafx.scene.paint.Color.web("#A66BFF")
            );

            Label dia = criarTexto(dias[i]);
            dia.setStyle(
                    "-fx-text-fill: #BFC4DA;" +
                            "-fx-font-size: 10px;"
            );

            coluna.getChildren().addAll(quantidade, barra, dia);
            grafico.getChildren().add(coluna);
        }

        cardSemana.getChildren().add(grafico);

        Label periodo = criarTexto(
                inicioSemana.format(formatoData) + " até " +
                        fimSemana.format(formatoData)
        );
        periodo.setStyle("-fx-text-fill: #AEB4D0; -fx-font-size: 10px;");
        cardSemana.getChildren().add(periodo);
        painelConteudo.getChildren().add(cardSemana);

        // 2. Recorde de volume para cada exercício.
        VBox cardRecordes = criarCard();
        cardRecordes.setStyle(
                "-fx-background-color: #20243B;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #A66BFF;" +
                        "-fx-border-radius: 14;" +
                        "-fx-padding: 14;"
        );

        Label tituloRecordes = criarTexto("🏆 RECORDES PESSOAIS");
        tituloRecordes.setStyle(
                "-fx-text-fill: #C9A4FF;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;"
        );
        cardRecordes.getChildren().add(tituloRecordes);


        Map<String, ExercicioRealizado> melhores = new LinkedHashMap<>();

        for (int i = 0; i < historico.getQuantidade(); i++) {
            RegistroTreino registro = historico.selecionar(i);

            if (registro == null || registro.getExercicios() == null) {
                continue;
            }

            ListaDinamica<ExercicioRealizado> exercicios =
                    registro.getExercicios();

            for (int j = 0; j < exercicios.getQuantidade(); j++) {
                ExercicioRealizado exercicio = exercicios.selecionar(j);

                if (exercicio == null) {
                    continue;
                }

                String grupo = exercicio.getGrupoMuscular();

                if (grupo == null || grupo.isBlank()) {
                    grupo = "Outros";
                }

                grupo = grupo.trim();

                ExercicioRealizado atual = melhores.get(grupo);

                if (atual == null ||
                        exercicio.getVolume() > atual.getVolume()) {
                    melhores.put(grupo, exercicio);
                }
            }
        }

        if (melhores.isEmpty()) {
            Label vazio = criarTexto(
                    "Ainda não há recordes. Conclua um treino para começar! 💪"
            );
            vazio.setWrapText(true);
            cardRecordes.getChildren().add(vazio);
        } else {
            for (Map.Entry<String, ExercicioRealizado> entrada
                    : melhores.entrySet()) {
                ExercicioRealizado e = entrada.getValue();

                Label item = criarTexto(
                        "💪 " + entrada.getKey() + " — " +
                                e.getNomeExercicio() + "\n" +
                                e.getSeries() + " séries × " +
                                e.getRepeticoes() + " repetições × " +
                                String.format(Locale.forLanguageTag("pt-BR"),
                                        "%.1f kg", e.getCarga())
                );

                item.setWrapText(true);
                item.setStyle(
                        "-fx-text-fill: #F0E8FF;" +
                                "-fx-padding: 8 0 8 0;"
                );

                cardRecordes.getChildren().add(item);
            }
        }

        painelConteudo.getChildren().add(cardRecordes);

        // 3. Lista de treinos concluídos.
        VBox cardTreinos = criarCard();
        cardTreinos.setStyle(
                "-fx-background-color: #20243B;" +
                        "-fx-background-radius: 14;" +
                        "-fx-border-color: #37E7D4;" +
                        "-fx-border-radius: 14;" +
                        "-fx-padding: 14;"
        );

        Label tituloTreinos = criarTexto("🏋️ TREINOS REALIZADOS");
        tituloTreinos.setStyle(
                "-fx-text-fill: #37E7D4;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: bold;"
        );
        cardTreinos.getChildren().add(tituloTreinos);

        if (historico.getQuantidade() == 0) {
            Label vazio = criarTexto(
                    "Você ainda não concluiu nenhum treino. " +
                            "Seu progresso aparecerá aqui! 🚀"
            );
            vazio.setWrapText(true);
            cardTreinos.getChildren().add(vazio);
        } else {
            for (int i = historico.getQuantidade() - 1; i >= 0; i--) {
                RegistroTreino registro = historico.selecionar(i);

                if (registro == null) {
                    continue;
                }

                String data = registro.getDataRealizacao() == null
                        ? "Data não informada"
                        : registro.getDataRealizacao().format(formatoData);

                int quantidade = registro.getExercicios() == null
                        ? 0
                        : registro.getExercicios().getQuantidade();

                VBox itemTreino = new VBox(5);
                itemTreino.setStyle(
                        "-fx-background-color: #292D49;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 10;"
                );

                Label nome = criarTexto(
                        "✅ " + registro.getNomeTreino()
                );
                nome.setStyle(
                        "-fx-text-fill: #FFFFFF;" +
                                "-fx-font-weight: bold;"
                );

                Label detalhes = criarTexto(
                        "📅 " + data + "   •   💪 " +
                                quantidade + " exercícios"
                );
                detalhes.setStyle(
                        "-fx-text-fill: #C4C8DE;" +
                                "-fx-font-size: 11px;"
                );


                itemTreino.getChildren().addAll(nome, detalhes);

                itemTreino.setStyle(
                        "-fx-background-color: #292D49;" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 10;" +
                                "-fx-cursor: hand;" +
                                "-fx-border-color: #A66BFF;" +
                                "-fx-border-radius: 10;"
                );

                itemTreino.setOnMouseClicked(evento ->
                        mostrarDetalhesTreino(registro)
                );

                cardTreinos.getChildren().add(itemTreino);
            }
        }

        painelConteudo.getChildren().add(cardTreinos);

        // Mantém a opção existente de excluir a conta.
        Button excluir = new Button("🗑️ EXCLUIR CONTA");
        excluir.setStyle(
                "-fx-background-color: #421E2A;" +
                        "-fx-text-fill: #FF7188;" +
                        "-fx-border-color: #A83C55;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-padding: 8 14 8 14;"
        );
        excluir.setOnAction(evento -> excluirConta());

        javafx.scene.layout.HBox linhaExcluir =
                new javafx.scene.layout.HBox(excluir);
        linhaExcluir.setAlignment(javafx.geometry.Pos.CENTER);
        linhaExcluir.setPadding(
                new javafx.geometry.Insets(8, 0, 12, 0)
        );

        painelConteudo.getChildren().add(linhaExcluir);
    }

    private void mostrarDetalhesTreino(RegistroTreino registro) {
        definirAbaAtiva(false);
        painelConteudo.getChildren().clear();

        // Botão para voltar ao histórico.
        Button voltar = new Button("‹  VOLTAR AO HISTÓRICO");
        voltar.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #37E7D4;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
        );

        voltar.setOnAction(evento -> mostrarHistorico());

        painelConteudo.getChildren().add(voltar);

        // Cabeçalho.
        Label titulo = criarTitulo("💪 DETALHES DO TREINO");
        painelConteudo.getChildren().add(titulo);

        Label nomeTreino = criarTexto(registro.getNomeTreino());
        nomeTreino.setStyle(
                "-fx-text-fill: #C9A4FF;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );
        nomeTreino.setWrapText(true);
        painelConteudo.getChildren().add(nomeTreino);

        if (registro.getDataRealizacao() != null) {
            Label data = criarTexto(
                    "📅 " + registro.getDataRealizacao().format(
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    )
            );
            data.setStyle("-fx-text-fill: #AEB4D0;");
            painelConteudo.getChildren().add(data);
        }

        painelConteudo.getChildren().add(
                criarTexto("EXERCÍCIOS REALIZADOS")
        );

        // Lista de exercícios salvos no registro.
        ListaDinamica<ExercicioRealizado> exercicios =
                registro.getExercicios();

        if (exercicios == null || exercicios.getQuantidade() == 0) {
            Label vazio = criarTexto(
                    "Nenhum exercício foi registrado neste treino."
            );
            vazio.setWrapText(true);
            painelConteudo.getChildren().add(vazio);
            return;
        }

        for (int i = 0; i < exercicios.getQuantidade(); i++) {
            ExercicioRealizado exercicio = exercicios.selecionar(i);

            if (exercicio == null) {
                continue;
            }

            VBox cardExercicio = criarCard();
            cardExercicio.setStyle(
                    "-fx-background-color: #20243B;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #A66BFF;" +
                            "-fx-border-radius: 12;" +
                            "-fx-padding: 14;"
            );

            Label nomeExercicio = criarTexto(
                    exercicio.getNomeExercicio()
            );
            nomeExercicio.setStyle(
                    "-fx-text-fill: #FFFFFF;" +
                            "-fx-font-size: 15px;" +
                            "-fx-font-weight: bold;"
            );
            nomeExercicio.setWrapText(true);

            Label grupoMuscular = criarTexto(
                    "💜 " + exercicio.getGrupoMuscular()
            );
            grupoMuscular.setStyle(
                    "-fx-text-fill: #C9A4FF;" +
                            "-fx-font-size: 12px;"
            );

            Label dados = criarTexto(
                    exercicio.getSeries() + " séries × " +
                            exercicio.getRepeticoes() + " repetições × " +
                            String.format(
                                    java.util.Locale.forLanguageTag("pt-BR"),
                                    "%.1f kg",
                                    exercicio.getCarga()
                            )
            );
            dados.setStyle(
                    "-fx-text-fill: #E5E7F5;" +
                            "-fx-font-size: 12px;"
            );
            dados.setWrapText(true);

            cardExercicio.getChildren().addAll(
                    nomeExercicio,
                    grupoMuscular,
                    dados
            );

            painelConteudo.getChildren().add(cardExercicio);
        }
    }

    private void definirAbaAtiva(boolean treinosAtivo) {
        botaoTreinos.setStyle(treinosAtivo
                ? "-fx-background-color: transparent; -fx-text-fill: #37E7D4; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 12 0 10 0;"
                : "-fx-background-color: transparent; -fx-text-fill: #7183AE; -fx-font-size: 12px; -fx-padding: 12 0 10 0;");
        botaoHistorico.setStyle(!treinosAtivo
                ? "-fx-background-color: transparent; -fx-text-fill: #37E7D4; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 12 0 10 0;"
                : "-fx-background-color: transparent; -fx-text-fill: #7183AE; -fx-font-size: 12px; -fx-padding: 12 0 10 0;");
    }

    private VBox criarCard() {
        VBox card = new VBox(9);
        card.setPadding(new Insets(16));
        card.setStyle("-fx-background-color: #20243B; -fx-background-radius: 14;");
        return card;
    }

    private Label criarTitulo(String texto) {
        Label label = new Label(texto);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 17px; -fx-font-weight: bold;");
        label.setWrapText(true);
        return label;
    }

    private Label criarTexto(String texto) {
        Label label = new Label(texto);
        label.setStyle("-fx-text-fill: #A5B0D0; -fx-font-size: 12px;");
        label.setWrapText(true);
        return label;
    }

    private String valorOuPadrao(String valor, String padrao) {
        return valor == null || valor.isBlank() ? padrao : valor;
    }

    private String formatarNumero(double numero) {
        if (numero == Math.rint(numero)) return String.valueOf((int) numero);
        return String.format(Locale.forLanguageTag("pt-BR"), "%.1f", numero);
    }

    private String formatarAltura(double altura) {
        if (altura > 0 && altura < 3) return formatarNumero(altura * 100) + " cm";
        return formatarNumero(altura) + " cm";
    }

    private void mostrarAviso(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
