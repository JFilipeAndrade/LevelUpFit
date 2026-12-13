package br.com.levelupfit.repositorio;

import br.com.levelupfit.model.treino.Treino;
import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.model.usuario.Personal;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;

public class RepositorioTreinos implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private ListaDinamica<Treino> treinos;
    private int proximoId;

    public RepositorioTreinos() {
        treinos = new ListaDinamica<>();
        proximoId = 1;
    }

    public Treino criarTreino(Aluno aluno, Personal personal) {

        if (aluno == null || personal == null) {
            throw new IllegalArgumentException(
                    "Aluno e Personal devem ser informados!"
            );
        }

        Treino treino = new Treino(
                proximoId,
                aluno,
                personal
        );

        treinos.anexar(treino);

        proximoId++;
        DadosAplicacao.salvarDados();

        return treino;
    }

    public ListaDinamica<Treino> getTreinos() {
        return treinos;
    }

    public ListaDinamica<Treino> getTreinosPorAluno(Aluno aluno) {

        ListaDinamica<Treino> treinosDoAluno =
                new ListaDinamica<>();

        if (aluno == null) {
            return treinosDoAluno;
        }

        for (int i = 0; i < treinos.getQuantidade(); i++) {

            Treino treino = treinos.selecionar(i);

            if (treino.getAluno() == aluno) {
                treinosDoAluno.anexar(treino);
            }
        }

        return treinosDoAluno;
    }

    /** Remove os treinos do personal excluído, preservando os exercícios do catálogo. */
    public void excluirTreinosPorPersonal(Personal personal) {
        for (int i = treinos.getQuantidade() - 1; i >= 0; i--) {
            if (treinos.selecionar(i).getPersonal() == personal) {
                treinos.apagar(i);
            }
        }
        DadosAplicacao.salvarDados();
    }


    /** Remove os treinos pertencentes ao aluno que excluiu a conta. */
    public void excluirTreinosPorAluno(Aluno aluno) {
        if (aluno == null) return;
        for (int i = treinos.getQuantidade() - 1; i >= 0; i--) {
            if (treinos.selecionar(i).getAluno() == aluno) {
                treinos.apagar(i);
            }
        }
        DadosAplicacao.salvarDados();
    }

    public int getQuantidade() {
        return treinos.getQuantidade();
    }
}
