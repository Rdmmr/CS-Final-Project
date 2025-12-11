public class TicTacToeCommand implements GameCommand {
    private TicTacToe game;
    private int row;
    private int col;
    private boolean player;

    public TicTacToeCommand(TicTacToe game, int row, int col, boolean player) {
        this.game = game;
        this.row = row;
        this.col = col;
        this.player = player;
    }

    @Override
    public void execute() {
        game.place(row, col, player);
    }
    @Override
    public void undo() {
        game.clearCell(row, col);
    }
}
