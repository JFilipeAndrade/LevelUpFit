package br.com.levelupfit.testes;

import br.com.levelupfit.repositorio.RepositorioExercicios;
import br.com.levelupfit.model.exercicio.Exercicio;

public class TesteRepositorioExercicios {

    public static void main(String[] args) {

        RepositorioExercicios repositorio =
                new RepositorioExercicios();

        repositorio.cadastrarExercicio(
                "Supino reto",
                "Peito",
                "Barra",
                "Exercício para o peitoral."
        );

        repositorio.cadastrarExercicio(
                "Agachamento",
                "Quadríceps",
                "Barra",
                "Exercício para as pernas."
        );

        System.out.println("EXERCÍCIOS CADASTRADOS:");

        for (int i = 0; i < repositorio.getQuantidade(); i++) {

            Exercicio exercicio =
                    repositorio.getExercicios().selecionar(i);

            System.out.println("--------------------");
            System.out.println("ID: " + exercicio.getId());
            System.out.println("Nome: " + exercicio.getNome());
            System.out.println("Grupo: " + exercicio.getGrupoMuscular());
            System.out.println("Equipamento: " + exercicio.getEquipamento());
            System.out.println("Descrição: " + exercicio.getDescricao());
        }

        System.out.println("--------------------");
        System.out.println("Quantidade: " + repositorio.getQuantidade());
    }
}
