package br.com.levelupfit.model.treino;

import java.io.Serializable;

public class ExercicioRealizado implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nomeExercicio;
    private final String grupoMuscular;
    private final int series;
    private final int repeticoes;
    private final double carga;

    public ExercicioRealizado(
            String nomeExercicio,
            String grupoMuscular,
            int series,
            int repeticoes,
            double carga) {

        this.nomeExercicio = nomeExercicio;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

    public String getNomeExercicio() {
        return nomeExercicio;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public double getCarga() {
        return carga;
    }

    public double getVolume() {
        return (double) series * repeticoes * carga;
    }
}
