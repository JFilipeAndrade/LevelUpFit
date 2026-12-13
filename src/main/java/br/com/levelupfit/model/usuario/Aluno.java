package br.com.levelupfit.model.usuario;

import java.util.HashSet;
import java.util.Set;
import br.com.levelupfit.model.treino.RegistroTreino;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.treino.RegistroTreino;

public class Aluno extends Usuario {

    private static final long serialVersionUID = 1L;

    private String genero;
    private int idade;
    private double peso;
    private double altura;
    private String objetivo;
    private Personal personalResponsavel;
    private int exerciciosConcluidos;
    private Set<Integer> treinosConcluidos = new HashSet<>();
    private ListaDinamica<RegistroTreino> historicoTreinos = new ListaDinamica<>();

    public Aluno(
            String nome,
            String email,
            String senha,
            String genero,
            int idade,
            double peso,
            double altura,
            String objetivo) {

        super(nome, email, senha);

        this.genero = genero;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
        this.exerciciosConcluidos = 0;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getExerciciosConcluidos() {
        return exerciciosConcluidos;
    }

    public void setExerciciosConcluidos(int exerciciosConcluidos) {
        this.exerciciosConcluidos = Math.max(0, exerciciosConcluidos);
    }

    /** Registra exercícios concluídos; a camada de controle salva depois a persistência. */
    public void registrarExerciciosConcluidos(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.exerciciosConcluidos += quantidade;
    }

    public Personal getPersonalResponsavel() {
        return personalResponsavel;
    }

    public void setPersonalResponsavel(Personal personalResponsavel) {
        this.personalResponsavel = personalResponsavel;
    }

    public boolean treinoFoiConcluido(int idTreino) {
        if (treinosConcluidos == null) {
            treinosConcluidos = new HashSet<>();
        }

        return treinosConcluidos.contains(idTreino);
    }

    public void registrarTreinoConcluido(int idTreino) {
        if (treinosConcluidos == null) {
            treinosConcluidos = new HashSet<>();
        }

        treinosConcluidos.add(idTreino);
    }

    public Set<Integer> getTreinosConcluidos() {
        if (treinosConcluidos == null) {
            treinosConcluidos = new HashSet<>();
        }

        return new HashSet<>(treinosConcluidos);
    }

    public void registrarTreino(RegistroTreino registro) {
        if (historicoTreinos == null) {
            historicoTreinos = new ListaDinamica<>();
        }

        historicoTreinos.anexar(registro);
    }

    public ListaDinamica<RegistroTreino> getHistoricoTreinos() {
        if (historicoTreinos == null) {
            historicoTreinos = new ListaDinamica<>();
        }

        return historicoTreinos;
    }
}