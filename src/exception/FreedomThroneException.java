package exception;

public class FreedomThroneException extends Exception {
    private final String godName;

    public FreedomThroneException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может покинуть трона, так как уже покинул его.";
    }
}
