public class AITurn implements TurnState{
    public void next(GameMode gameMode) {
        gameMode.setTurn(new AITurn());
    }
}
