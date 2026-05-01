public class Board {
    private final int rows;
    private final int cols;
    private Symbol[][] grid;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Symbol[rows][cols];

        //Initially the board is filled with empty values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

        public boolean isValidMove(Position pos){
            return pos.row>=0 && pos.row < rows  && pos.col>=0 && pos.col<cols && grid[pos.row][pos.col] == Symbol.EMPTY;
        }

        public void makeMove(Position pos, Symbol symbol){
            grid[pos.row][pos.col] = symbol;
        }

        private boolean isWinningLine(Symbol[] line){
            Symbol s = line[0];
            for(Symbol symbol: line){
                if(symbol != s){
                    return false;
                }
            }
            return true;
        }

        public void checkGameState(GameContext context, Player currentPlayer){
            //logic for checking rows
            for(int i=0; i<rows; i++){
                if(grid[i][0]!=Symbol.EMPTY && isWinningLine(grid[i])){
                    context.next(currentPlayer, true);
                    return;
                }
            }

            //logic for checking columns
            for(int i=0; i<cols; i++){
                Symbol[] column = new Symbol[rows];
                for(int j=0; j<rows;j++){
                    column[j] = grid[j][i];
                }
                if(column[0] != Symbol.EMPTY && isWinningLine(column)){
                    context.next(currentPlayer, true);
                    return;
                }
            }

            //logic for checking diagonally both diagonal
            Symbol[] diag1 = new Symbol[Math.min(rows, cols)];
            Symbol[] diag2 = new Symbol[Math.min(rows, cols)];

            for(int i=0; i<Math.min(rows,cols); i++){
                diag1[i] = grid[i][i];
                diag2[i] = grid[i][cols - 1 -i];
            }
            if(diag1[0]!=Symbol.EMPTY && isWinningLine(diag1)){
                context.next(currentPlayer, true);
                return;
            }
            if(diag2[0] != Symbol.EMPTY && isWinningLine(diag2)){
                context.next(currentPlayer, true);
                return;
            }
        }
    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Symbol symbol = grid[i][j];
                switch (symbol) {
                    case X:
                        System.out.print(" X ");
                        break;
                    case O:
                        System.out.print(" O ");
                        break;
                    case EMPTY:
                    default:
                        System.out.print(" . ");
                }
                if (j < cols - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < rows - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }
}
