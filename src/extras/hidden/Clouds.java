package extras.hidden;

public class Clouds {
    private GateState state = GateState.CLOSED;

    public void open() {
        state = GateState.OPEN;
        System.out.println("Статус облаков - открытый.");
    }

    public void close() {
        state = GateState.CLOSED;
        System.out.println("Статус облаков - закрытый.");
    }

    public GateState getState() {
        return state;
    }
}
