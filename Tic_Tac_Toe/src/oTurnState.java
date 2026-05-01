public class oTurnState implements GameState{
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {
        if(hasWon){
            context.setState(new oWonState());
        }
        else{
            context.setState(new xTurnState());
        }
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
