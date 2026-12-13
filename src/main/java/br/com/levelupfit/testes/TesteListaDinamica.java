import br.com.levelupfit.estruturas.listaDinamica.ListaDinamica;

public static void main(String[] args) {

    ListaDinamica<String> lista = new ListaDinamica<>();

    for (int i = 1; i <= 9; i++) {

        lista.anexar("Aluno " + i);

    }


    Object[] todos = lista.selecionarTodos();

    System.out.println("Todos os elementos:");

    for (Object elemento : todos) {

        System.out.println(elemento);

    }

}
