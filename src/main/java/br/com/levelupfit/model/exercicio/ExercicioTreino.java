package br.com.levelupfit.model.exercicio;

public class ExercicioTreino implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private Exercicio exercicio;
    private int series;
    private int repeticoes;
    private double carga;

    public ExercicioTreino(
            Exercicio exercicio,
            int series,
            int repeticoes,
            double carga) {

        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

    public Exercicio getExercicio() {
        return exercicio;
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

    public void setSeries(int series) {
        this.series = series;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    @Override
    public String toString() {
        return getExercicio().getNome();
    }
}
