public class BlackJackFactory extends GameModeFactory{
    @Override
    protected GameMode createGameMode() {
        return new BlackJack();
    }
}
