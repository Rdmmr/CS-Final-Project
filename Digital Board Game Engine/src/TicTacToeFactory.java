import java.util.Scanner;

public class TicTacToeFactory extends GameModeFactory{
    @Override
    protected GameMode createGameMode() {
        TicTacToe game = new TicTacToe();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose opponent difficulty level: 1. Easy 2. Advanced");
        int choice = scanner.nextInt();
        if (choice == 1) {
            game.setAIStrategy(new EasyTicTacToeAI());
        }
        else {
            game.setAIStrategy(new AdvancedTicTacToeAI());
        }
        return game;
    }
}
