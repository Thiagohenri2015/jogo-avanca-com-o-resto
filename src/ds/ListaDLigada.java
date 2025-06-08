package ds;

public class ListaDLigada {
    private CelulaDLigada primeira;
    private CelulaDLigada ultima;
    private int total = 0;

    public void adiciona(Object elemento) {
        if(total==0) {
            this.adicionaNoComeco(elemento);
        } else {
            this.adicionaNoFinal(elemento);
        }
    }

    public void adiciona(Object elemento, int posicao) {
        if(posicao == 0) {
            this.adiciona(elemento);
        } else if (posicao == this.total) {
            this.adiciona(elemento);
        } else {
            CelulaDLigada anterior = this.pegaCelula(posicao-1);
            CelulaDLigada nova = new CelulaDLigada(elemento, anterior.getProximo());
            nova.setAnterior(anterior);
            anterior.setProximo(nova);
            total++;
        }
    }

    public void remove(Object elemento) {
        if(total==0) {
            System.out.println("A lista está vazia.");
        } else {
            CelulaDLigada at = this.primeira;
            int posicao = 0;
            while (at != null) {
                if(at.getElemento().equals(elemento)) {
                    this.remove(posicao);
                    break;
                }
                at = at.getProximo();
                posicao++;
            }
            System.out.println("A música desejada não está na playlist.");
        }
    }

    public CelulaDLigada pegaPorNome(Object elemento) {
        CelulaDLigada at = this.primeira;
        while (at != null) {
            if(at.getElemento().equals(elemento)) {
                return at;
            }
        }
        throw new IllegalArgumentException("Não há musicas com esse nome.");
    }

    private boolean posicaoOcupada(int posicao) {
        return posicao >= 0 && posicao < this.total;
    }

    public Object pega(int posicao) {
        return pegaCelula(posicao).getElemento();
    }


    private CelulaDLigada pegaCelula(int posicao) {
        if(!posicaoOcupada(posicao)) {
            throw new IllegalArgumentException("Posição não existente.");
        }
        CelulaDLigada at = primeira;

        for(int i = 0; i < posicao; i++) {
            at = at.getProximo();
        }
        return at;
    }

    public void removeDoFim() {
        if(!posicaoOcupada(total-1)) {
            throw new IllegalArgumentException("Posição não existente.");
        }
        if(total == 1) {
            this.removeDoComeco();
        } else {
            CelulaDLigada penultima =  this.ultima.getAnterior();
            this.ultima = penultima;
            total--;
        }
    }

    public void remove(int posicao) {
        if(!posicaoOcupada(posicao)) {
            throw new IllegalArgumentException("Posição não existente.");
        }
        if(posicao == 0) {
            this.removeDoComeco();
        } else {
            CelulaDLigada anterior = pegaCelula(posicao-1);
            CelulaDLigada atual = anterior.getProximo();
            CelulaDLigada proxima = atual.getProximo();
            anterior.setProximo(proxima);
            proxima.setAnterior(anterior);
            total--;
        }
    }

    private void removeDoComeco() {
        if(!posicaoOcupada(total-1)) {
            throw new IllegalArgumentException("Posição não existente.");
        }
        if(total == 1) {
            this.primeira = null;
        } else {
            this.primeira = this.primeira.getProximo();
            this.primeira.setAnterior(null);
        }
        total--;
    }

    private void adicionaNoFinal(Object elemento) {
        CelulaDLigada c = new CelulaDLigada(elemento);
        this.ultima.setProximo(c);
        c.setAnterior(this.ultima);
        this.ultima = c;
        this.total++;
    }

    private void adicionaNoComeco(Object elemento) {
        if(total == 0) {
            CelulaDLigada c = new CelulaDLigada(elemento);
            this.primeira = c;
            this.ultima = c;
        } else {
            CelulaDLigada c = new CelulaDLigada(elemento, primeira);
            this.primeira.setAnterior(c);
            this.primeira = c;
        }
        total++;
    }

    public int tamanho() {
        return total;
    }

}
