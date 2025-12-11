public class PausedState implements GameState {
    private GameState prevState;

    public PausedState(GameState prevState) {
        this.prevState = prevState;
    }

    public void next(GameMode gameMode) {
        System.out.println("Unpaused!");
        gameMode.setState(prevState);
    }
    public void prev(GameMode gameMode) {
        System.out.println("Unpaused!");
        gameMode.setState(prevState);
    }
    public void pause(GameMode gameMode) {
        System.out.println("All ready paused!");
    }
    public void printState() {
        System.out.println("Paused!");
    }
}
