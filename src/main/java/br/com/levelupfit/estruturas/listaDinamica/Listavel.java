package br.com.levelupfit.estruturas.listaDinamica;

public interface Listavel<T> {

    void anexar(T dado);
    void inserir(int posicao, T dado);
    T selecionar(int posicao);
    Object[] selecionarTodos();
    void atualizar(int posicao, T novoDado);
    T apagar(int posicao);

    boolean estaCheia();
    boolean estaVazia();
    String imprimir();
    int getQuantidade();
}