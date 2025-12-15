package exception;

public class EmploymentThroneException extends Exception {
    private final String godName;

    public EmploymentThroneException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может сесть на трон, так как уже сидит на нём.";
    }
}
