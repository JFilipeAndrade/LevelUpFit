package br.com.levelupfit.model.treino;

import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import java.io.Serializable;
import java.time.LocalDate;

public class RegistroTreino implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int idTreino;
    private final String nomeTreino;
    private final LocalDate dataRealizacao;
    private final ListaDinamica<ExercicioRealizado> exercicios;

    public RegistroTreino(
            int idTreino,
            String nomeTreino,
            LocalDate dataRealizacao,
            ListaDinamica<ExercicioRealizado> exercicios) {

        this.idTreino = idTreino;
        this.nomeTreino = nomeTreino;
        this.dataRealizacao = dataRealizacao;
        this.exercicios = exercicios;
    }

    public int getIdTreino() {
        return idTreino;
    }

    public String getNomeTreino() {
        return nomeTreino;
    }

    public LocalDate getDataRealizacao() {
        return dataRealizacao;
    }

    public ListaDinamica<ExercicioRealizado> getExercicios() {
        return exercicios;
    }
}