public class LobbyState implements GameState {
    public void next(GameMode gameMode) {
        System.out.println("Leaving Lobby... Game now in progress.");
        gameMode.setState(new InProgressState());
    }
    public void prev(GameMode gameMode) {
        System.out.println("There is no previous state before Lobby.");
    }
    public void pause(GameMode gameMode) {
        System.out.println("Pausing Lobby... ");
        gameMode.setState(new PausedState(gameMode.getState()));
    }
    public void printState() {
        System.out.println("In the Lobby");
    }

}
