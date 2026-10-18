package comp3350.kaiwe.domain.exceptions;

public class InvalidTimerOperationException extends RuntimeException {
    public InvalidTimerOperationException(String message) {
        super(message);
    }
}
