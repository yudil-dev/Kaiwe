package domain;

public class InvalidSessionNumberException extends RuntimeException {
    public InvalidSessionNumberException(String message) {
        super(message);
    }
}
