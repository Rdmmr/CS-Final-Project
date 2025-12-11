public class AdvancedTicTacToeAI implements AIStrategy{
    public GameCommand command(GameMode game) {
        TicTacToe t = (TicTacToe) game;
        int[] cell = getBestMove(t);
        return new TicTacToeCommand(t, cell[0], cell[1], false);
    }

    public int[] getBestMove(TicTacToe game) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = null;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (game.board[i][j] == ' ' || game.board[i][j] == '\0') {
                    game.board[i][j] = game.getCurrentPlayer();

                    int x = minimax(game, false);

                    game.board[i][j] = ' ';

                    if (x > bestScore) {
                        bestScore = x;
                        bestMove = new int[] {i, j};
                    }
                }
            }
        }
        return bestMove;
    }
    public int minimax(TicTacToe game, boolean debug) {
        if (game.checkWinner('O')) return 1;
        if (game.checkWinner('X')) return -1;
        if (game.isBoardFull())    return 0;

        char player = debug ? 'O' : 'X';
        int bestScore = debug ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (game.board[i][j] == ' ' || game.board[i][j] == '\0') {
                    game.board[i][j] = player;

                    int x = minimax(game, !debug);

                    game.board[i][j] = ' ';

                    if (debug) {
                        bestScore = Math.max(bestScore, x);
                    }
                    else {
                        bestScore = Math.min(bestScore, x);
                    }
                }
            }
        }
        return bestScore;
    }
}
