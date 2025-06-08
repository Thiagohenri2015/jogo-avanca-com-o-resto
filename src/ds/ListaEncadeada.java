package ds;

import java.util.Comparator;

public class ListaEncadeada {
    private Celula primeira;
    private Celula ultima;
    private int total = 0;

    public void adiciona(Object elemento) {
        if (total == 0) adicionaNoComeco(elemento);
        else {
            Celula c = new Celula(elemento);
            ultima.setProximo(c);
            ultima = c;
            total++;
        }
    }

    public void adicionaNoComeco(Object elemento) {
        Celula novaC = new Celula(elemento, this.primeira);
        this.primeira = novaC;
        if(total == 0) {
            this.ultima = novaC;
        }
        total++;
    }

    private boolean posicaoOcupada(int posicao) {
        return posicao >= 0 && posicao < total;
    }

    public Object pega(int posicao) {
        return pegaCelula(posicao).getElemento();
    }

    private Celula pegaCelula(int posicao) {
        if(!posicaoOcupada(posicao)) {
            throw new IllegalArgumentException("Posição não existente");
        }
        Celula at = primeira;

        for(int i = 0; i < posicao; i++) {
            at = at.getProximo();
        }
        return at;
    }

    public void removeDoComeco() {
        if(!posicaoOcupada(0)) {
            throw new IllegalArgumentException("Lista vazia");
        }

        primeira = primeira.getProximo();
        total = total-1;
        if(total == 0) ultima = null;
    }

    public void bubbleSort() {
        if(this.total <= 1) {
            return;
        }
        Comparator<Object> comparator = Comparator.comparing(Object::toString);
        boolean trocado = true;

        while(trocado) {
            trocado = false;
            Celula atual = this.primeira;
            Celula prox = atual.getProximo();
            Celula anterior = null;

            while (prox != null) {
                if (comparator.compare(atual.getElemento(), prox.getElemento()) > 0) {
                    Object temp = atual.getElemento();
                    atual.setElemento(prox.getElemento());
                    prox.setElemento(temp);
                    trocado = true;
                }

                anterior = atual;
                atual = prox;
                prox = prox.getProximo();
            }
        }
    }

    public int tamanho() {
        return total;
    }

    @Override
    public String toString() {
        if(total==0) {
            return "[]";
        }

        StringBuilder str = new StringBuilder("[");
        Celula atual = this.primeira;

        for(int i = 0; i < total-1; i++) {
            str.append(atual.getElemento());
            str.append(", ");
            atual = atual.getProximo();
        }

        str.append(atual.getElemento());
        str.append("]");

        return str.toString();
    }
}
