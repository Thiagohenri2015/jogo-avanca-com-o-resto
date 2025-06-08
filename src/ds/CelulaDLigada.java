package ds;

public class CelulaDLigada {
    CelulaDLigada proximo;
    Object elemento;
    CelulaDLigada anterior;

    public CelulaDLigada(Object elemento) {
        this.elemento = elemento;
    }

    public CelulaDLigada(Object elemento, CelulaDLigada proximo) {
        this.elemento = elemento;
        this.proximo = proximo;
    }

    public CelulaDLigada getProximo() {
        return proximo;
    }

    public void setProximo(CelulaDLigada proximo) {
        this.proximo = proximo;
    }

    CelulaDLigada getAnterior() {
        return anterior;
    }

    void setAnterior(CelulaDLigada anterior) {
        this.anterior = anterior;
    }

    public Object getElemento() {
        return elemento;
    }

    public void setElemento(Object elemento) {
        this.elemento = elemento;
    }


    @Override
    public String toString() {
        return this.elemento.toString();
    }
}
