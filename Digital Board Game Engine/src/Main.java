import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        GameModeFactory factory;
        GameMode gamemode;
        Scanner scanner = new Scanner(System.in);
        int rand = (int) (Math.random() * 3);

        System.out.println("Select a game mode:");
        System.out.println("1. BlackJack");
        System.out.println("2. TicTacToe");
        System.out.println("3. Uno");
        System.out.println("4. Random");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> factory = new BlackJackFactory();
            case 2 -> factory = new TicTacToeFactory();
            case 3 -> factory = new UnoFactory();
            default -> {
                switch (rand) {
                    case 0 -> factory = new BlackJackFactory();
                    case 1 -> factory = new TicTacToeFactory();
                    case 2 -> factory = new UnoFactory();
                    default -> throw new IllegalStateException("Unexpected value: " + rand);
                }
            }
        }

        gamemode = factory.create();
        gamemode.addObserver(new ConsoleObserver());
        System.out.println(gamemode);
        gamemode.printState();

        System.out.println("Start Game? y/n");
        String answer = scanner.next();
        if (answer.equals("y")) {
            gamemode.nextState();
        }



    }
}