package POOudemy.DesafioGpt2;

public class ContaNaoExisteException extends RuntimeException {
    public ContaNaoExisteException(String message) {
        super(message);
    }
}
