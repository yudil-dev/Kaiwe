package domain;

public class InvalidPeriodLengthException extends RuntimeException {
    public InvalidPeriodLengthException(String message) {
        super(message);
    }
}
