package br.com.levelupfit.estruturas.listaDinamica;

import br.com.levelupfit.estruturas.NoDuplo;
import java.io.Serializable;

public class ListaDinamica<T> implements Listavel<T>, Serializable {

    private static final long serialVersionUID = 1L;

    private int quantidade;
    private int tamanho;

    private NoDuplo<T> ponteiroInicio;
    private NoDuplo<T> ponteiroFim;

    // Cria uma lista com capacidade inicial de 10 elementos
    public ListaDinamica() {
        this(10);
    }

    // Permite criar uma lista com outra capacidade
    public ListaDinamica(int tamanho) {

        if (tamanho <= 0) {
            throw new IllegalArgumentException(
                    "O tamanho deve ser maior que zero!"
            );
        }

        this.quantidade = 0;
        this.tamanho = tamanho;
        this.ponteiroInicio = null;
        this.ponteiroFim = null;
    }

    @Override
    public void anexar(T dado) {

        if (estaCheia()) {
            throw new RuntimeException("Lista Cheia!");
        }

        NoDuplo<T> novoNo = new NoDuplo<>();
        novoNo.setDado(dado);

        if (estaVazia()) {
            ponteiroInicio = novoNo;
        } else {
            ponteiroFim.setProximo(novoNo);
            novoNo.setAnterior(ponteiroFim);
        }
        ponteiroFim = novoNo;
        quantidade++;
    }

    @Override
    public void inserir(int posicao, T dado) {
        if (estaCheia()) {
            throw new RuntimeException("Lista Cheia!");
        }

        if (posicao < 0 || posicao > quantidade) {
            throw new IndexOutOfBoundsException(
                    "Indice Invalido!"
            );
        }

        NoDuplo<T> novoNo = new NoDuplo<>();
        novoNo.setDado(dado);

        NoDuplo<T> ponteiroAnterior = null;
        NoDuplo<T> ponteiroProximo = ponteiroInicio;

        for (int i = 0; i < posicao; i++) {

            ponteiroAnterior = ponteiroProximo;
            ponteiroProximo = ponteiroProximo.getProximo();

        }

        if (ponteiroAnterior != null) {

            ponteiroAnterior.setProximo(novoNo);

        } else {

            ponteiroInicio = novoNo;

        }

        if (ponteiroProximo != null) {

            ponteiroProximo.setAnterior(novoNo);

        } else {

            ponteiroFim = novoNo;

        }

        novoNo.setAnterior(ponteiroAnterior);
        novoNo.setProximo(ponteiroProximo);

        quantidade++;
    }

    @Override
    public T selecionar(int posicao) {

        validarPosicao(posicao);

        NoDuplo<T> ponteiroAuxiliar = ponteiroInicio;

        for (int i = 0; i < posicao; i++) {

            ponteiroAuxiliar = ponteiroAuxiliar.getProximo();

        }

        return ponteiroAuxiliar.getDado();
    }


    @Override
    public Object[] selecionarTodos() {

        if (estaVazia()) {
            throw new RuntimeException("Lista Vazia!");
        }

        Object[] dadosTemporarios = new Object[quantidade];

        NoDuplo<T> ponteiroAuxiliar = ponteiroInicio;

        for (int i = 0; i < quantidade; i++) {

            dadosTemporarios[i] = ponteiroAuxiliar.getDado();

            ponteiroAuxiliar = ponteiroAuxiliar.getProximo();

        }

        return dadosTemporarios;
    }

    @Override
    public void atualizar(int posicao, T novoDado) {

        validarPosicao(posicao);

        NoDuplo<T> ponteiroAuxiliar = ponteiroInicio;

        for (int i = 0; i < posicao; i++) {

            ponteiroAuxiliar = ponteiroAuxiliar.getProximo();

        }

        ponteiroAuxiliar.setDado(novoDado);
    }

    @Override
    public T apagar(int posicao) {

        validarPosicao(posicao);

        NoDuplo<T> ponteiroAuxiliar = ponteiroInicio;

        for (int i = 0; i < posicao; i++) {

            ponteiroAuxiliar = ponteiroAuxiliar.getProximo();

        }

        NoDuplo<T> ponteiroAnterior =
                ponteiroAuxiliar.getAnterior();

        NoDuplo<T> ponteiroProximo =
                ponteiroAuxiliar.getProximo();

        if (ponteiroAnterior != null) {

            ponteiroAnterior.setProximo(ponteiroProximo);

        } else {

            ponteiroInicio = ponteiroProximo;

        }

        if (ponteiroProximo != null) {

            ponteiroProximo.setAnterior(ponteiroAnterior);

        } else {

            ponteiroFim = ponteiroAnterior;

        }

        quantidade--;

        return ponteiroAuxiliar.getDado();
    }

    @Override
    public boolean estaCheia() {

        return quantidade == tamanho;
    }

    @Override
    public boolean estaVazia() {

        return quantidade == 0;
    }

    @Override
    public int getQuantidade() {

        return quantidade;
    }

    @Override
    public String imprimir() {

        String resultado = "[";

        NoDuplo<T> ponteiroAuxiliar = ponteiroInicio;

        for (int i = 0; i < quantidade; i++) {

            resultado += ponteiroAuxiliar.getDado();

            if (i != quantidade - 1) {
                resultado += ",";
            }

            ponteiroAuxiliar = ponteiroAuxiliar.getProximo();
        }

        resultado += "]";

        return resultado;
    }

    private void validarPosicao(int posicao) {

        if (estaVazia()) {
            throw new RuntimeException("Lista Vazia!");
        }

        if (posicao < 0 || posicao >= quantidade) {

            throw new IndexOutOfBoundsException(
                    "Indice Invalido!"
            );

        }
    }
}
