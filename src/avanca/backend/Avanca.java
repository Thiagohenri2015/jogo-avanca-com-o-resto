package avanca.backend;

import ds.ListaEncadeada;

import java.util.Scanner;

public class Avanca {
    private int posicao_inicial = 0;
    private ListaEncadeada tabuleiro = new ListaEncadeada();
    private Jogador j = new Jogador(true);
    private Jogador j2 = new Jogador(false);

    public Avanca() {
        iniciarTabuleiro();
    }

    private void iniciarTabuleiro() {
        int[] casas = {
                43, 24, 36, 15, 77, 52, 65, 11, 91, 12, 83, 59, 34, 26, 81, 45, 54, 23, 17, 88, 76, 35, 62, 97, 49, 67, 29, 94, 41, 73, 58, 30, 61, 95, 18, 33, 75, 21, 0, 86, 39, 98, 19, 71, 44, 51, 80, 96, 1, -1
        };
        for (int i = 0; i < casas.length; i++) {
            tabuleiro.adiciona(casas[i]);
        }
    }

    private int verificaFinal() {
        int fim=(this.tabuleiro.tamanho()-1);

        if(this.j.getCasaPtr()==fim)
        {
            return 1;
        } else if(this.j2.getCasaPtr()==fim) {
            return 2;
        } else {
            return 0;
        }
    }

    private int verificaDivisao(int divisor, int dividendo, int resto) {
        return divisor * dividendo + resto;
    }

    private boolean verificaMovimento(int div, int div_calculado) {
        return div == div_calculado;
    }

    public void jogarTurno() throws EndGameException {
        /**
         * Realizando algumas transformações para padronizar o uso de int
         * por todo o código.
         */
        Jogador act_j;
        Jogador nex_j;
        boolean isJ;
        if (this.j.isJogada()) {
            isJ = true;
            act_j = this.j;
            nex_j = this.j2;
        }
        else {
            isJ = false;
            act_j = this.j2;
            nex_j = this.j;
        }

        int rolagem = (int) (Math.ceil(Math.random() * 6));
        int casa = (int) (tabuleiro.pega(act_j.getCasaPtr()));

        System.out.println("Turno do Jogador: " + act_j.getLabel());
        System.out.println("Você está na casa: " + casa);
        System.out.println("E tirou: " + rolagem + " no dado!");

        int resto = casa % rolagem;
        int posicao_nova = posicao_inicial + resto;

        // TODO: REMOVER SCANNER E IMPLEMENTAR NA GUI
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dê a divisão (sem o resto): ");
        int div_calculado = Integer.parseInt(scanner.nextLine());
        System.out.println("Dê o resto: ");
        int resto_calculado = Integer.parseInt(scanner.nextLine());

        boolean verificar = this.verificaMovimento(casa,
                verificaDivisao(div_calculado, rolagem, resto_calculado));

        if(!(resto + act_j.getCasaPtr() > this.tabuleiro.tamanho()-1)) {
            act_j = act_j.mover(verificar, resto, nex_j);
        } else {
            act_j = act_j.mover(true, 0, nex_j);
        }
            if(isJ) {
                this.j=act_j;
                this.j2=nex_j;
            } else {
                this.j2=act_j;
                this.j=nex_j;
            }


        int fim = verificaFinal();
        if(fim!=0) {
            switch (fim) {
                case 1:
                    throw new EndGameException("Jogador 1 venceu!");
                case 2:
                    throw new EndGameException("Jogador 2 venceu!");
            }
        }
    }

    public Jogador getJ() {
        return j;
    }

    public Jogador getJ2() {
        return j2;
    }

    public int getPosicao_inicial() {
        return posicao_inicial;
    }

    public ListaEncadeada getTabuleiro() {
        return tabuleiro;
    }
}
