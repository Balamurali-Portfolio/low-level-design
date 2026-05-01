import java.util.Scanner;

public class HumanStrategy implements PlayerStrategy{
    private String playerName;
    private Scanner sc;

    public HumanStrategy(String name){
        this.playerName = name;
        this.sc = new Scanner(System.in);
    }

    @Override
    public Position makeMove(Board board){
        while(true){
            System.out.printf(" %s, Enter your move [row, col]", playerName);

            try{
                int row = sc.nextInt();
                int col = sc.nextInt();

                Position move = new Position(row, col);

                if(board.isValidMove(move)){
                    return move;
                }
                System.out.println("Invalid Move");
            }
            catch(Exception e){
                System.out.println("Invalid Move, PLease Enter the Valid Move");
                sc.nextLine(); //clear the input buffer
            }

        }



    }
}
