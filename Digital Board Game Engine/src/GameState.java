public interface GameState {
    void next(GameMode gameMode);
    void prev(GameMode gameMode);
    void pause(GameMode gameMode);
    void printState();
}
