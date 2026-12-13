package br.com.levelupfit.repositorio;

import br.com.levelupfit.model.usuario.Aluno;
import br.com.levelupfit.model.usuario.Personal;
import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;
import br.com.levelupfit.model.usuario.Usuario;

public class RepositorioUsuarios implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private ListaDinamica<Aluno> alunos;
    private ListaDinamica<Personal> personals;

    public RepositorioUsuarios() {

        alunos = new ListaDinamica<>();
        personals = new ListaDinamica<>();

    }

    public ListaDinamica<Aluno> getAlunos() {

        return alunos;

    }

    public ListaDinamica<Personal> getPersonals() {

        return personals;

    }


    public void cadastrarAluno(Aluno aluno) {

        if (emailExiste(aluno.getEmail())) {
            throw new IllegalArgumentException(
                    "Este email já está cadastrado!"
            );
        }

        alunos.anexar(aluno);
        DadosAplicacao.salvarDados();
    }

    public void cadastrarPersonal(Personal personal) {

        if (emailExiste(personal.getEmail())) {
            throw new IllegalArgumentException(
                    "Este email já está cadastrado!"
            );
        }

        personals.anexar(personal);
        DadosAplicacao.salvarDados();
    }

    public boolean emailExiste(String email) {

        // Verifica os alunos
        for (int i = 0; i < alunos.getQuantidade(); i++) {

            Aluno aluno = alunos.selecionar(i);
            if (aluno.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        // Verifica os personals
        for (int i = 0; i < personals.getQuantidade(); i++) {

            Personal personal = personals.selecionar(i);

            if (personal.getEmail().equalsIgnoreCase(email)) {
                return true;
            }

        }
        return false;
    }

    public Usuario autenticar(String email, String senha) {

        // Procura entre os alunos
        for (int i = 0; i < alunos.getQuantidade(); i++) {

            Aluno aluno = alunos.selecionar(i);

            if (aluno.getEmail().equalsIgnoreCase(email)) {

                if (aluno.getSenha().equals(senha)) {
                    return aluno;
                }

                return null;
            }
        }

        // Procura entre os personals
        for (int i = 0; i < personals.getQuantidade(); i++) {

            Personal personal = personals.selecionar(i);

            if (personal.getEmail().equalsIgnoreCase(email)) {

                if (personal.getSenha().equals(senha)) {
                    return personal;
                }

                return null;
            }
        }

        return null;
    }


    // Retorna os alunos que ainda não possuem Personal
    public ListaDinamica<Aluno> getAlunosSemPersonal() {

        ListaDinamica<Aluno> alunosSemPersonal = new ListaDinamica<>();

        for (int i = 0; i < alunos.getQuantidade(); i++) {

            Aluno aluno = alunos.selecionar(i);

            if (aluno.getPersonalResponsavel() == null) {
                alunosSemPersonal.anexar(aluno);
            }
        }

        return alunosSemPersonal;
    }


    // Associa um aluno ao Personal
    public void associarAluno(Aluno aluno, Personal personal) {

        if (aluno == null || personal == null) {
            throw new IllegalArgumentException(
                    "Aluno e Personal devem ser informados!"
            );
        }

        if (aluno.getPersonalResponsavel() != null) {
            throw new IllegalArgumentException(
                    "Este aluno já possui um Personal!"
            );
        }

        aluno.setPersonalResponsavel(personal);
        DadosAplicacao.salvarDados();
    }

    public void desassociarAluno(Aluno aluno, Personal personal) {

        if (aluno == null || personal == null) {

            throw new IllegalArgumentException(
                    "Aluno e Personal devem ser informados!"
            );
        }

        if (aluno.getPersonalResponsavel() != personal) {

            throw new IllegalArgumentException(
                    "Este aluno não está associado a este Personal!"
            );
        }

        aluno.setPersonalResponsavel(null);
        DadosAplicacao.salvarDados();
    }



    /** Exclui o personal e desvincula os alunos, sem excluir os alunos. */
    public void excluirPersonal(Personal personal) {
        if (personal == null) {
            throw new IllegalArgumentException("Personal não informado.");
        }
        int indice = -1;
        for (int i = 0; i < personals.getQuantidade(); i++) {
            if (personals.selecionar(i) == personal) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            throw new IllegalArgumentException("Personal não encontrado.");
        }
        for (int i = 0; i < alunos.getQuantidade(); i++) {
            Aluno aluno = alunos.selecionar(i);
            if (aluno.getPersonalResponsavel() == personal) {
                aluno.setPersonalResponsavel(null);
            }
        }
        personals.apagar(indice);
        DadosAplicacao.salvarDados();
    }


    /** Exclui a conta do aluno e o desvincula do personal, sem afetar o catálogo de exercícios. */
    public void excluirAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não informado.");
        }
        for (int i = 0; i < alunos.getQuantidade(); i++) {
            if (alunos.selecionar(i) == aluno) {
                aluno.setPersonalResponsavel(null);
                alunos.apagar(i);
                DadosAplicacao.salvarDados();
                return;
            }
        }
        throw new IllegalArgumentException("Aluno não encontrado.");
    }

    // Retorna somente os alunos de um Personal
    public ListaDinamica<Aluno> getAlunosPorPersonal(Personal personal) {

        ListaDinamica<Aluno> alunosDoPersonal = new ListaDinamica<>();

        if (personal == null) {
            return alunosDoPersonal;
        }

        for (int i = 0; i < alunos.getQuantidade(); i++) {

            Aluno aluno = alunos.selecionar(i);

            if (aluno.getPersonalResponsavel() == personal) {
                alunosDoPersonal.anexar(aluno);
            }
        }

        return alunosDoPersonal;
    }
}
