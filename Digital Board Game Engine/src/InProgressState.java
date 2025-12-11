public class InProgressState implements GameState {
    public void next(GameMode gameMode) {
        System.out.println("Game finished!");
        gameMode.setState(new FinishedState());
    }
    public void prev(GameMode gameMode) {
        System.out.println("Moving back to lobby.");
        gameMode.setState(new LobbyState());
    }
    public void pause(GameMode gameMode) {
        System.out.println("Pausing...");
        gameMode.setState(new PausedState(gameMode.getState()));
    }
    public void printState() {
        System.out.println("Game in progress");
    }
}
