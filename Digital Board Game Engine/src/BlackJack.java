import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BlackJack extends GameMode{
    private List<Integer> deck;
    private List<Integer> hand;
    private List<Integer> dealerHand;
    private AIStrategy strategy;

    public BlackJack() {
        strategy = new DealerStrategy();
        deck = new ArrayList<Integer>();
        hand = new ArrayList<>();
        dealerHand = new ArrayList<>();

        for (int i = 1; i <= 11; i++) {
            int x = 4;
            if (i == 10) x += 12;
            for (int j = 0; j < x; j++) {
                deck.add(i);
            }
        }

    }

    @Override
    public void start() {
        nextState();
        shuffleDeck();
        dealInitialCards();
        notifyObservers();
    }

    private void shuffleDeck() {
        Collections.shuffle(deck);
        notifyObservers();
    }
    private void dealInitialCards() {
        hand.add(deck.remove(0));
        hand.add(deck.remove(0));
        notifyObservers();
    }

    public void hit() {
        hand.add(deck.remove(0));
        notifyObservers();
    }
    public void stand() {
        System.out.println("Passing to dealer.");
        nextTurn();
    }

    public String toString() {
        return "Black Jack";
    }
}
