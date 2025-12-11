public class FinishedState implements GameState {
    public void next(GameMode gameMode) {
        System.out.println("Game is finshed! nothing next");
    }
    public void prev(GameMode gameMode) {
        System.out.println("Returning to game.");
        gameMode.setState(new InProgressState());
    }
    public void pause(GameMode gameMode) {
        System.out.println("Game is over, no reason to pause!");
    }
    public void printState() {
        System.out.println("Finished Game");
    }
}
