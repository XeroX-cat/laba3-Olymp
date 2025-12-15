package exception;

public class NoErrandException extends Exception {
    private final String godName;

    public NoErrandException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может отойти от трона Геры без поручения.";
    }
}
