package ds;

public class ListaCircular {
    private Celula ponteiro;
    int total = 0;

    public ListaCircular() {
        ponteiro = null;
    }

    public void adiciona(Object elemento) {
        Celula c = new Celula(elemento);
        if (ponteiro == null) {
            ponteiro = c;
            c.setProximo(ponteiro);
        } else {
            c.setProximo(ponteiro.getProximo()); // ricardo, matheus, pedro, gabriel
            this.ponteiro.setProximo(c);
            this.ponteiro = c;
        }
        total++;
    }

    public void remove() {
        if(this.ponteiro != null) {
            if(this.ponteiro == this.ponteiro.getProximo()) {
                this.ponteiro = null;
            } else {
                this.ponteiro.getProximo()
                        .setProximo(this.ponteiro.getProximo().getProximo());
                total--;
            }
        }
    }

    public void proximo() {
        this.ponteiro = ponteiro.getProximo();
    }

    public Object getElemento() {
        return this.ponteiro.getElemento();
    }

    public boolean ultimoElemento() {
            return this.ponteiro == this.ponteiro.getProximo();
    }

    public void avanca(int pos) {
        for(int i = 1; i <= pos; i++) {
            this.proximo();
        }
    }

    public int tamanho() {
        return this.total;
    }

    @Override
    public String toString() {
        if(this.ponteiro == null) return "[]";
        StringBuilder s = new StringBuilder("[" + this.getElemento());

        Celula oldPonteiro = this.ponteiro;
        for(this.proximo(); oldPonteiro != ponteiro; this.proximo()) {
            s.append(", ").append(this.getElemento());
        }

        return s+"]";

    }
}
