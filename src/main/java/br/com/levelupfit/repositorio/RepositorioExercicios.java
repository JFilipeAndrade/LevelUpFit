
package br.com.levelupfit.repositorio;

import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.exercicio.Exercicio;

public class RepositorioExercicios implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private ListaDinamica<Exercicio> exercicios;
    private int proximoId;

    public RepositorioExercicios() {
        exercicios = new ListaDinamica<>();
        proximoId = 1;
    }

    public void cadastrarExercicio(
            String nome,
            String grupoMuscular,
            String equipamento,
            String descricao) {

        int indiceGrupo = br.com.levelupfit.model.exercicio.GrupoMuscular
                .buscarGrupo(grupoMuscular);

        if (indiceGrupo == -1) {
            throw new IllegalArgumentException(
                    "Grupo muscular inválido!"
            );
        }

        Exercicio exercicio = new Exercicio(
                proximoId,
                nome,
                br.com.levelupfit.model.exercicio.GrupoMuscular
                        .getGrupo(indiceGrupo),
                equipamento,
                descricao
        );

        exercicios.anexar(exercicio);
        proximoId++;
        DadosAplicacao.salvarDados();
    }

    public ListaDinamica<Exercicio> getExercicios() {
        return exercicios;
    }

    public int getQuantidade() {
        return exercicios.getQuantidade();
    }


    public void atualizarExercicio(
            int id,
            String nome,
            String grupoMuscular,
            String equipamento,
            String descricao) {

        int indiceGrupo = br.com.levelupfit.model.exercicio.GrupoMuscular
                .buscarGrupo(grupoMuscular);

        if (indiceGrupo == -1) {
            throw new IllegalArgumentException(
                    "Grupo muscular inválido!"
            );
        }

        for (int i = 0; i < exercicios.getQuantidade(); i++) {

            Exercicio exercicio = exercicios.selecionar(i);

            if (exercicio.getId() == id) {

                exercicio.setNome(nome);

                exercicio.setGrupoMuscular(
                        br.com.levelupfit.model.exercicio.GrupoMuscular
                                .getGrupo(indiceGrupo)
                );

                exercicio.setEquipamento(equipamento);

                exercicio.setDescricao(descricao);
                DadosAplicacao.salvarDados();

                return;
            }
        }

        throw new IllegalArgumentException(
                "Exercício não encontrado!"
        );
    }


    public void excluirExercicio(int id) {

        for (int i = 0; i < exercicios.getQuantidade(); i++) {

            Exercicio exercicio = exercicios.selecionar(i);

            if (exercicio.getId() == id) {

                exercicios.apagar(i);
                DadosAplicacao.salvarDados();

                return;
            }
        }

        throw new IllegalArgumentException(
                "Exercício não encontrado!"
        );
    }

}
