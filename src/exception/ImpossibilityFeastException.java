package exception;

public class ImpossibilityFeastException extends Exception {
    private final String throne;

    public ImpossibilityFeastException(String godName) {
        this.throne = godName;
    }

    public String getMessage() {
        return throne + " не выполняют условие для начала пира.";
    }
}
