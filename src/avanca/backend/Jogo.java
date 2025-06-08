package avanca.backend;

public class Jogo {
    public static void main(String[] args) {
        Avanca avanca = new Avanca();
        while (true) {
            try {
                avanca.jogarTurno();
            } catch (EndGameException e) {
                break;
            }
        }


    }
}
