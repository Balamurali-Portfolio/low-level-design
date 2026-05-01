public class GameContext {
    private GameState currentState;

    public GameContext(){
        currentState = new xTurnState();
    }

    public void setState(GameState currentState){
        this.currentState = currentState;
    }

    public void next(Player player, boolean hasWon){
        currentState.next(this, player, hasWon);
    }

    public GameState getCurrentState(){
        return currentState;
    }

    public boolean isGameOver(){
        return currentState.isGameOver();
    }
}
