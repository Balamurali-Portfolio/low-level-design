public class Player {
    private PlayerStrategy playerStrategy;
    private Symbol symbol;

    public Player(Symbol symbol, PlayerStrategy playerStrategy){
        this.symbol = symbol;
        this.playerStrategy = playerStrategy;
    }

    public Symbol getSymbol(){
        return symbol;
    }


    public PlayerStrategy getPlayerStrategy(){
        return playerStrategy;
    }


}
