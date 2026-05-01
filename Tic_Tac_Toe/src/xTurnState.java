public class xTurnState implements GameState {

    @Override
    public void next(GameContext context, Player player, boolean hasWon) {
        if(hasWon){
            context.setState(new xWonState());
        }
        else{
            context.setState(new oTurnState());
        }
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
