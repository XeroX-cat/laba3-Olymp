package exception;

public class UnableLeaveOlympusException extends Exception {
    private final String godName;

    public UnableLeaveOlympusException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может перемещаться между Олимпом и землёй.";
    }
}