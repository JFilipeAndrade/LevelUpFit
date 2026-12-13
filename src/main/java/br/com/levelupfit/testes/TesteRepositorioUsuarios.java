
package br.com.levelupfit.testes;

import br.com.levelupfit.repositorio.RepositorioUsuarios;
import br.com.levelupfit.model.usuario.Aluno;

public class TesteRepositorioUsuarios {

    public static void main(String[] args) {

        RepositorioUsuarios repositorio =
                new RepositorioUsuarios();

        Aluno aluno = new Aluno(
                "João",
                "joao@email.com",
                "123456",
                "Masculino",
                20,
                70.0,
                1.75,
                "Hipertrofia"
        );

        repositorio.cadastrarAluno(aluno);

        System.out.println(
                "Quantidade de alunos: "
                        + repositorio.getAlunos().getQuantidade()
        );

        System.out.println(
                "Aluno cadastrado: "
                        + repositorio.getAlunos().selecionar(0).getNome()
        );

    }

}
