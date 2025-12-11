public class ConsoleObserver implements GameObserver {
    @Override
    public void onStateChange(GameMode game) {
        System.out.println("Game updated:");
        game.printState();
    }
}