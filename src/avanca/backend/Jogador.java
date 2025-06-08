package avanca.backend;

public class Jogador {
    private int casaPtr;
    private boolean isJogada;
    private String label;
    static int jogadores=0;

    public Jogador(boolean isJogada) {
        this.casaPtr = 0;
        this.isJogada = isJogada;
        label = jogadores+1+"";
        jogadores++;
    }

    public int getCasaPtr() {
        return casaPtr;
    }

    public Jogador mover(boolean isAcerto, int passos, Jogador j) {
        if(isAcerto) {
           casaPtr += passos;
        }
        setJogada(!this.isJogada, j);
        return this;
    }

    public boolean isJogada() {
        return isJogada;
    }

    public void setJogada(boolean jogada, Jogador j2) {
        j2.setJogada(!jogada);
        isJogada = jogada;
    }

    private void setJogada(boolean jogada) {
        isJogada = jogada;
    }

    public String getLabel() {
        return label;
    }
}
