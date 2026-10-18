package comp3350.kaiwe.domain.exceptions;

public class InvalidSessionNumberException extends RuntimeException {
    public InvalidSessionNumberException(String message) {
        super(message);
    }
}
