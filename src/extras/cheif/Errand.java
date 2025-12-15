package extras.cheif;

public record Errand(String description, Location location) {
    @Override
    public String toString() {
        return "Поручение: " + description + ", место выполнения: " + location;
    }
}