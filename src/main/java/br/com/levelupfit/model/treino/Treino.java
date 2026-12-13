package br.com.levelupfit.model.treino;

import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.model.usuario.Personal;
import br.com.levelupfit.model.exercicio.ExercicioTreino;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;

public class Treino implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private Aluno aluno;
    private Personal personal;

    private ListaDinamica<ExercicioTreino> exercicios;

    public Treino(
            int id,
            Aluno aluno,
            Personal personal) {

        this.id = id;
        this.aluno = aluno;
        this.personal = personal;

        exercicios = new ListaDinamica<>();
    }

    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Personal getPersonal() {
        return personal;
    }

    public ListaDinamica<ExercicioTreino> getExercicios() {
        return exercicios;
    }

    public void adicionarExercicio(ExercicioTreino exercicio) {
        exercicios.anexar(exercicio);
    }
}
