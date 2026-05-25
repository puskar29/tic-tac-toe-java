import java.util.Scanner;

public class Main {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static char currentPlayer = 'X';

    //Displaying Board
    public static void displayBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");

            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);

                if (j < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
        System.out.println();
    }

    //Placing mark
    public static boolean placeMark(int row, int col){
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' '){
            board[row][col] = currentPlayer;
            return true;
        }
        return false;
    }

    //Check who is the winner
    public static boolean checkWinner() {
        //Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer &&
                    board[i][1] == currentPlayer &&
                    board[i][2] == currentPlayer) {

                return true;
            }
        }

        //Columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == currentPlayer &&
                    board[1][i] == currentPlayer &&
                    board[2][i] == currentPlayer) {
                return true;
            }
        }

        //Diagonals
        if (board[0][0] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][2] == currentPlayer) {
            return true;
        }

        if (board[0][2] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][0] == currentPlayer) {

            return true;
        }
        return false;
    }

    //Checking draw
    public static boolean isDraw(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' '){
                    return false;
                }
            }
        }
        return true;
    }

    //Switch player
    public static void switchPlayer(){
        if (currentPlayer == 'X'){
            currentPlayer = '0';
        }
        else{
            currentPlayer = 'X';
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean gameRunning = true;

        System.out.println("==== Tic Tac Toe ====");
        while (gameRunning){
            displayBoard();
            System.out.println("Player " + currentPlayer + " Turn");

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter col (0-2): ");
            int col = sc.nextInt();

            if (placeMark(row, col)) {

                if (checkWinner()) {
                    displayBoard();
                    System.out.print("Player " + currentPlayer + " Wins!");
                    gameRunning = false;
                }

                //Checking draw
                else if (isDraw()) {
                    displayBoard();
                    System.out.println("Game Draw!");
                    gameRunning = false;
                } else {
                    switchPlayer();
                }
            }
                else {
                    System.out.println("Invalid Move! Try Again.");
                }
            }
        sc.close();
    }
}
