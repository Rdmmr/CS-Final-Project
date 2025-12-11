import java.util.List;
import java.util.ArrayList;

public class TicTacToe extends GameMode{
    final char[][] board = new char[3][3];

    public void start() {

    }

    public void place(int r, int c, boolean player) {
        if(player) {
            board[r][c] = 'X';
        }
        else {
            board[r][c] = 'O';
        }
    }
    public void clearCell(int r, int c) {
        board[r][c] = ' ';
    }

    public int[] getRandomAvailableCell() {
        List<int[]> available = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ' || board[i][j] == '\0') {
                    available.add(new int[] {i, j});
                }
            }
        }

        if (available.isEmpty()) return null;

        return available.get((int)(Math.random() * available.size()));
    }

    public void printBoard() {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print("|" + c + "|");
            }
            System.out.println();
        }
    }

    public boolean checkWinner(char p) {
        for (int r = 0; r < 3; r++)
            if (board[r][0] == p && board[r][1] == p && board[r][2] == p)
                return true;

        for (int c = 0; c < 3; c++)
            if (board[0][c] == p && board[1][c] == p && board[2][c] == p)
                return true;

        return (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
                (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }
    public boolean isBoardFull() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == ' ')
                    return false;
        return true;
    }
    public char getCurrentPlayer() {
        return 'O';
    }

    public String toString() {
        this.printBoard();
        return "Tic Tac Toe";
    }
}
