public class EasyTicTacToeAI implements AIStrategy{
    public GameCommand command(GameMode game) {
        TicTacToe t = (TicTacToe) game;
        int[] cell = t.getRandomAvailableCell();
        return new TicTacToeCommand(t, cell[0], cell[1], false);
    }
}
