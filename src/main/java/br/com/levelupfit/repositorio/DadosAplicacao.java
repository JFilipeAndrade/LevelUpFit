package br.com.levelupfit.repositorio;

public class DadosAplicacao {

    private static RepositorioUsuarios repositorio;
    private static RepositorioExercicios repositorioExercicios;
    private static RepositorioTreinos repositorioTreinos;

    static {
        Object[] dados = PersistenciaDados.carregar();
        if (dados != null) {
            try {
                repositorio = (RepositorioUsuarios) dados[0];
                repositorioExercicios = (RepositorioExercicios) dados[1];
                repositorioTreinos = (RepositorioTreinos) dados[2];
            } catch (RuntimeException e) {
                System.err.println("Arquivo de dados incompatível; iniciando base vazia: " + e.getMessage());
            }
        }
        if (repositorio == null) repositorio = new RepositorioUsuarios();
        if (repositorioExercicios == null) repositorioExercicios = new RepositorioExercicios();
        if (repositorioTreinos == null) repositorioTreinos = new RepositorioTreinos();
    }

    public static RepositorioUsuarios getRepositorio() { return repositorio; }
    public static RepositorioExercicios getRepositorioExercicios() { return repositorioExercicios; }
    public static RepositorioTreinos getRepositorioTreinos() { return repositorioTreinos; }

    public static void salvarDados() {
        PersistenciaDados.salvar(repositorio, repositorioExercicios, repositorioTreinos);
    }
}
