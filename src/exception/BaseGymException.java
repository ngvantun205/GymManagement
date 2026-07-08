package exception;

public class BaseGymException extends Exception {
    public BaseGymException(String message) {
        super(message);
    }
    public BaseGymException(String message, Throwable cause) {
        super(message, cause);
    }
}
