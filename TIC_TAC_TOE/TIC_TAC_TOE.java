import java.util.Scanner;

public class TIC_TAC_TOE {
   
    static char[][] board = new char[3][3];
    static char playerSymbol  = 'X';
    // Creating Board 👍
    static void createBoard(){ // creating the board 
        for(int i = 0;i < 3 ; i++){
            for(int j = 0 ; j < 3;j++){
                board[i][j] =' ';
            }
        }
    }

    // Printing Board 👍
    static void printBoard(){
        System.out.println("----------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("----------");
            
        }
    }

    static boolean isMoveValid(int row , int col){
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }

    static void switchPlayer(){
        playerSymbol = (playerSymbol) == 'X' ? 'O' : 'X';
    }

    static boolean isWinner(){
        // rows
        for(int i = 0 ; i < 3 ; i++){
            if (board[i][0] == playerSymbol && board[i][1] == playerSymbol && board[i][2] == playerSymbol ) {
                return true;
            }
        }
        // columns
        for(int j = 0 ; j < 3 ; j++){
            if (board[0][j] == playerSymbol && board[1][j] == playerSymbol && board[2][j] == playerSymbol ) {
                return true;
            }
        }

        // Diagonals

        
            if (board[0][0] == playerSymbol && board[1][1] == playerSymbol && board[2][2] == playerSymbol) {
                return true;
            }
        
        // Secondary Diagonals
        
            if (board[0][2] == playerSymbol && board[1][1] == playerSymbol && board[2][0] == playerSymbol) {
                return true;
            }
        

        return false;


    }


    static boolean isDraw(){
        for(int i = 0 ; i < 3 ; i++){
            for(int j = 0 ; j < 3 ; j++){
                if (board[i][j] == ' ') 
                    return false;

            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe!");

        createBoard();
        while (true) {
            printBoard();// printing the Board 
            System.out.println("Player " + playerSymbol + ", enter row (0-2) and column (0-2): ");

            int row = input.nextInt();
            int col = input.nextInt();

            if (isMoveValid(row, col)) {
                board[row][col] = playerSymbol;


                if (isWinner()) {
                    printBoard();
                    System.out.println("Player : "+playerSymbol+" Wins !!!");
                    break;
                }

                if (isDraw()) {
                    printBoard();
                    System.out.println("This Match is a DRAW !!!");
                    break;
                }

                switchPlayer();
            }else{
                System.out.println("Invalid Move Try Again !!! ");
            }
        }

        input.close();
    }
}
