package exception;

public class LocationSimilarityException extends Exception {
    private final String godName;

    public LocationSimilarityException(String godName) {
        this.godName = godName;
    }

    public String getMessage() {
        return godName + " не может переместиться в данную локацию, так как уже находится в ней.";
    }
}
