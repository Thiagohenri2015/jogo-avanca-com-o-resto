package ds;

public class Pilha {
    ListaEncadeada lista = new ListaEncadeada();
    int total = 0;

    public void push(Object elemento)
    {
        this.lista.adicionaNoComeco(elemento);
        this.total++;
    }

    public Object pop()
    {
        if(!vazio())
        {
            Object obj = lista.pega(0);
            this.remove();
            this.total--;
            return obj;
        }
        return null;
    }

    public Object peek()
    {
        if(!vazio())
        {
            return lista.pega(0);
        }
        return null;
    }

    public int size()
    {
        return this.total;
    }

    public boolean vazio()
    {
        return lista.tamanho() == 0;
    }

    public boolean top()
    {
        return total > 0;
    }

    private void remove()
    {
        lista.removeDoComeco();
    }
}
