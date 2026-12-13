package br.com.levelupfit.controller;

import br.com.levelupfit.repositorio.DadosAplicacao;
import br.com.levelupfit.estruturas.filaDinamica.FilaDinamica;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.exercicio.ExercicioTreino;
import br.com.levelupfit.model.treino.Treino;
import br.com.levelupfit.model.usuario.Aluno;
import javafx.scene.layout.GridPane;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import br.com.levelupfit.model.treino.RegistroTreino;
import br.com.levelupfit.model.treino.ExercicioRealizado;
import java.time.LocalDate;

public class ExecucaoTreinoController {

    @FXML private HBox painelEtapas;
    @FXML private Label labelNomeExercicio;
    @FXML private Label labelGrupoMuscular;
    @FXML private Label labelDescricao;
    @FXML private Label labelCarga;
    @FXML private Label labelRepeticoes;
    @FXML private GridPane painelSeries;
    @FXML private VBox painelDescanso;
    @FXML private VBox painelPrincipal;
    @FXML private HBox painelBotoes;

    private FilaDinamica<EtapaExercicio> filaExercicios;

    private Treino treino;
    private Aluno aluno;

    private EtapaExercicio etapaAtual;
    private boolean treinoFinalizado = false;

    private static class EtapaExercicio {
        private final ExercicioTreino exercicio;
        private final int numeroOriginal;
        private int seriesConcluidas;

        private EtapaExercicio(ExercicioTreino exercicio,
                               int numeroOriginal) {
            this.exercicio = exercicio;
            this.numeroOriginal = numeroOriginal;
            this.seriesConcluidas = 0;
        }
    }

    public void configurarTreino(Treino treino, Aluno aluno) {
        this.treino = treino;
        this.aluno = aluno;

        filaExercicios = new FilaDinamica<>();

        for (int i = 0; i < treino.getExercicios().getQuantidade(); i++) {
            ExercicioTreino exercicio = treino.getExercicios().selecionar(i);

            EtapaExercicio etapa = new EtapaExercicio(exercicio, i + 1);

            filaExercicios.enfileirar(etapa);
            etapasDaSessao.add(etapa);
        }

        mostrarExercicioAtual();
    }

    private void mostrarExercicioAtual() {
        if (filaExercicios == null || filaExercicios.estaVazia()) {
            concluirTreino();
            return;
        }

        etapaAtual = filaExercicios.frente();

        ExercicioTreino item = etapaAtual.exercicio;

        labelNomeExercicio.setText(item.getExercicio().getNome());

        labelGrupoMuscular.setText(
                String.valueOf(item.getExercicio().getGrupoMuscular())
        );

        String descricao = item.getExercicio().getDescricao();

        labelDescricao.setText(
                descricao == null || descricao.isBlank()
                        ? "Nenhuma descrição informada."
                        : descricao
        );

        labelCarga.setText(formatarCarga(item.getCarga()) + " kg");

        labelRepeticoes.setText(
                String.valueOf(item.getRepeticoes())
        );

        painelDescanso.setVisible(false);
        painelDescanso.setManaged(false);

        painelBotoes.setVisible(true);
        painelBotoes.setManaged(true);

        atualizarBarraEtapas();
        atualizarCirculosSeries();
    }

    private void atualizarBarraEtapas() {
        painelEtapas.getChildren().clear();

        int indiceAtual = etapasDaSessao.indexOf(etapaAtual);
        if (indiceAtual < 0) return;

        // Mostra até 3 exercícios por vez.
        int inicio = Math.max(0, indiceAtual - 1);
        int fim = Math.min(etapasDaSessao.size(), inicio + 3);

        // Se estiver perto do final, mantém a faixa preenchida quando possível.
        inicio = Math.max(0, fim - 3);

        for (int i = inicio; i < fim; i++) {
            EtapaExercicio etapa = etapasDaSessao.get(i);

            Label marcador = new Label(
                    "Exercício " + etapa.numeroOriginal
            );

            marcador.setWrapText(false);
            marcador.setMinWidth(javafx.scene.layout.Region.USE_PREF_SIZE);
            marcador.setStyle(
                    etapa == etapaAtual
                            ? "-fx-background-color: #37E7D4; " +
                            "-fx-text-fill: #080D1E; " +
                            "-fx-font-weight: bold; " +
                            "-fx-background-radius: 8; " +
                            "-fx-padding: 9 10 9 10;"
                            : "-fx-background-color: #20243B; " +
                            "-fx-text-fill: #A5B0D0; " +
                            "-fx-background-radius: 8; " +
                            "-fx-padding: 9 10 9 10;"
            );

            painelEtapas.getChildren().add(marcador);
        }
    }

    private List<EtapaExercicio> obterEtapasNaOrdemDaFila() {
        List<EtapaExercicio> etapas = new ArrayList<>();


        for (int i = 0; i < treino.getExercicios().getQuantidade(); i++) {
            // A ordem é mantida pela lista auxiliar da sessão.
        }

        etapas.addAll(etapasDaSessao);

        return etapas;
    }

    private final List<EtapaExercicio> etapasDaSessao = new ArrayList<>();

    private void atualizarCirculosSeries() {
        painelSeries.getChildren().clear();

        int totalSeries = etapaAtual.exercicio.getSeries();

        for (int i = 0; i < totalSeries; i++) {
            Label circulo = new Label(String.valueOf(i + 1));

            circulo.setMinSize(42, 42);
            circulo.setPrefSize(42, 42);
            circulo.setMaxSize(42, 42);
            circulo.setStyle(estiloCirculo(i));

            int coluna = i % 5;
            int linha = i / 5;

            painelSeries.add(circulo, coluna, linha);
        }
    }

    private String estiloCirculo(int indice) {
        if (indice < etapaAtual.seriesConcluidas) {
            return "-fx-background-color: #37E7D4; " +
                    "-fx-text-fill: #080D1E; " +
                    "-fx-background-radius: 50; " +
                    "-fx-alignment: center; " +
                    "-fx-font-weight: bold;";
        }

        if (indice == etapaAtual.seriesConcluidas) {
            return "-fx-background-color: transparent; " +
                    "-fx-border-color: #37E7D4; " +
                    "-fx-border-width: 2; " +
                    "-fx-text-fill: #37E7D4; " +
                    "-fx-background-radius: 50; " +
                    "-fx-border-radius: 50; " +
                    "-fx-alignment: center; " +
                    "-fx-font-weight: bold;";
        }

        return "-fx-background-color: transparent; " +
                "-fx-border-color: #7183AE; " +
                "-fx-text-fill: #7183AE; " +
                "-fx-background-radius: 50; " +
                "-fx-border-radius: 50; " +
                "-fx-alignment: center;";
    }

    @FXML
    private void proximaSerie() {
        if (etapaAtual == null) {
            return;
        }

        if (etapaAtual.seriesConcluidas < etapaAtual.exercicio.getSeries()) {
            etapaAtual.seriesConcluidas++;
        }

        atualizarCirculosSeries();

        if (etapaAtual.seriesConcluidas >= etapaAtual.exercicio.getSeries()) {
            mostrarDescanso();
        }
    }

    private void mostrarDescanso() {
        painelBotoes.setVisible(false);
        painelBotoes.setManaged(false);

        painelDescanso.setVisible(true);
        painelDescanso.setManaged(true);
    }

    @FXML
    private void continuarAposDescanso() {
        if (etapaAtual == null) {
            return;
        }

        filaExercicios.desenfileirar();

        etapasDaSessao.remove(etapaAtual);

        mostrarExercicioAtual();
    }

    @FXML
    private void pularExercicio() {
        if (filaExercicios == null || filaExercicios.estaVazia()) {
            return;
        }

        EtapaExercicio pulado = filaExercicios.desenfileirar();

        filaExercicios.enfileirar(pulado);

        etapasDaSessao.remove(pulado);
        etapasDaSessao.add(pulado);

        mostrarExercicioAtual();
    }

    @FXML
    private void solicitarSaida() {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacao.setTitle("Encerrar treino");
        confirmacao.setHeaderText(null);
        confirmacao.setContentText(
                "Tem certeza que deseja encerrar o treino? " +
                        "Se você sair antes de concluir, seus pontos " +
                        "não serão contabilizados."
        );

        ButtonType confirmar = new ButtonType("CONFIRMAR");
        ButtonType cancelar = new ButtonType("CANCELAR");

        confirmacao.getButtonTypes().setAll(confirmar, cancelar);

        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.orElse(cancelar) == confirmar) {
            voltarParaTelaAluno();
        }
    }

    private void registrarHistoricoTreino() {
        ListaDinamica<ExercicioRealizado> exerciciosRealizados =
                new ListaDinamica<>();

        for (int i = 0;
             i < treino.getExercicios().getQuantidade();
             i++) {

            ExercicioTreino item =
                    treino.getExercicios().selecionar(i);

            ExercicioRealizado realizado = new ExercicioRealizado(
                    item.getExercicio().getNome(),
                    item.getExercicio().getGrupoMuscular(),
                    item.getSeries(),
                    item.getRepeticoes(),
                    item.getCarga()
            );

            exerciciosRealizados.anexar(realizado);
        }

        RegistroTreino registro = new RegistroTreino(
                treino.getId(),
                "Treino " + treino.getId(),
                LocalDate.now(),
                exerciciosRealizados
        );

        aluno.registrarTreino(registro);
    }

    private void concluirTreino() {
        if (treinoFinalizado) {
            return;
        }

        treinoFinalizado = true;

        int quantidade = treino.getExercicios().getQuantidade();

        aluno.registrarExerciciosConcluidos(quantidade);
        aluno.registrarTreinoConcluido(treino.getId());

        registrarHistoricoTreino();

        DadosAplicacao.salvarDados();

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Treino concluído");
        alerta.setHeaderText("Parabéns!");
        alerta.setContentText(
                "Você concluiu todos os exercícios do treino. " +
                        "Seus pontos foram contabilizados."
        );
        alerta.showAndWait();

        voltarParaTelaAluno();
    }

    private void voltarParaTelaAluno() {
        try {
            FXMLLoader carregador = new FXMLLoader(
                    getClass().getResource(
                            "/br/com/levelupfit/view/TelaAlunoView.fxml"
                    )
            );

            Parent raiz = carregador.load();

            TelaAlunoController controlador = carregador.getController();
            controlador.configurarAluno(aluno);

            Stage palco = (Stage) painelPrincipal.getScene().getWindow();
            palco.setScene(new Scene(raiz, 360, 800));

        } catch (IOException e) {
            e.printStackTrace();

            mostrarErro(
                    "Não foi possível retornar à tela do aluno."
            );
        }
    }

    private String formatarCarga(double carga) {
        if (carga == Math.rint(carga)) {
            return String.valueOf((int) carga);
        }

        return String.valueOf(carga).replace('.', ',');
    }

    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
