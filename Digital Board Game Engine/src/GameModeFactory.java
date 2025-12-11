public abstract class GameModeFactory {
    public GameMode create() {
        GameMode gameMode = createGameMode();
        return gameMode;
    }
    protected abstract GameMode createGameMode();
}
