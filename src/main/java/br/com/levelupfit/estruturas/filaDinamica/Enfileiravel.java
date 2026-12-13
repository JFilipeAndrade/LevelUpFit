package br.com.levelupfit.estruturas.filaDinamica;

public interface Enfileiravel<T> {

    void enfileirar(T dado);
    T frente();    // Metodos auxiliares
    T tras();
    void atualizarInicio(T dado);
    void atualizarFim(T dado);
    T desenfileirar();


    boolean estaCheia();
    boolean estaVazia();
    String imprimir();
}