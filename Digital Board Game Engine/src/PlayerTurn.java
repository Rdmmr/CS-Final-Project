public class PlayerTurn implements TurnState{
    public void next(GameMode gameMode) {
        gameMode.setTurn(new AITurn());
    }
}
