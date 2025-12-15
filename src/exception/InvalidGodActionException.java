package exception;

public class InvalidGodActionException extends RuntimeException {
    private final String godName;

    public InvalidGodActionException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " жёстко нарушил правила перемещения Олимпа.";
    }
}
