import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public abstract class GameMode {
    final List<GameObserver> observers = new ArrayList<>();
    private GameState state = new LobbyState();
    private TurnState turn = new PlayerTurn();

    private Deque<GameCommand> commandHistory = new ArrayDeque<>();

    private AIStrategy strategy;

    public void addObserver(GameObserver o) { observers.add(o); }
    public void removeObserver(GameObserver o) { observers.remove(o); }

    public abstract void start();

    protected void notifyObservers() {
        for (GameObserver o : observers)
            o.onStateChange(this);
    }
    public GameState getState() {
        return state;
    }
    public void setState(GameState state) {
        this.state = state;
        notifyObservers();
    }

    public TurnState getTurn() {
        return turn;
    }
    public void setTurn(TurnState turn) {
        this.turn = turn;
    }

    public void nextState() {
        state.next(this);
        notifyObservers();
    }
    public void prevState() {
        state.prev(this);
        notifyObservers();
    }
    public void pauseState() {
        state.pause(this);
        notifyObservers();
    }
    public void printState() {
        state.printState();
    }

    public void nextTurn() {
        turn.next(this);
    }

    public void performCommand(GameCommand cmd) {
        cmd.execute();
        commandHistory.push(cmd);
        notifyObservers();
    }
    public void undo() {
        if (!commandHistory.isEmpty()) {
            commandHistory.pop().undo();
            notifyObservers();
        }
    }

    public void setAIStrategy(AIStrategy strategy) {
        this.strategy = strategy;
    }
}
