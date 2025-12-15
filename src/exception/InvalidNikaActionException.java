package exception;

public class InvalidNikaActionException extends Exception {
    private final String godName;

    public InvalidNikaActionException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может перемещаться самостоятельно, без Зевса.";
    }
}
