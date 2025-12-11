public class UnoFactory extends GameModeFactory{
    @Override
    protected GameMode createGameMode() {
        return new Uno();
    }
}
