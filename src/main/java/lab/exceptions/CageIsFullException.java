package lab.exceptions;

public class CageIsFullException extends RuntimeException {
    public CageIsFullException(String message) {
        super(message);
    }
}