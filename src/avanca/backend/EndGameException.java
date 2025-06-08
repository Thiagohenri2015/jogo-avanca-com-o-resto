package avanca.backend;

public class EndGameException extends Exception {
    public EndGameException(String message) {
        super(message);
        System.out.println(message);
    }
}
