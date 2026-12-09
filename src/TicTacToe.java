import java.util.Scanner;

public class TicTacToe {

    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board [][] = new String[ROW][COL];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int turn;
        boolean cont = true;
        int rowInput;
        int colInput;
        String currentPlayer;
        boolean winner;
        boolean invalidMove;

        while (cont) {
            clearBoard();
            currentPlayer = "X";
            turn = 1;
            winner = false;
            while (!winner) {
                do {
                    System.out.println("\n" + currentPlayer + "'s turn!");
                    display();
                    rowInput = SafeInput.getRangedInt(in, "Enter the row to place your move in", 1,3);
                    rowInput--;
                    colInput = SafeInput.getRangedInt(in, "Enter the column to place your move in", 1,3);
                    colInput--;
                    if (isValidMove(rowInput, colInput)) {
                        invalidMove = false;
                        board[rowInput][colInput] = currentPlayer;
                    } else {
                        System.out.println("\nInvalid move!");
                        invalidMove = true;
                    }
                } while (invalidMove);
                if (turn >= 3) {
                    if (isWin("X")) {
                        System.out.println("\nX wins!");
                        display();
                        winner = true;
                    } else if (isWin("O")) {
                        System.out.println("\nO wins!");
                        display();
                        winner = true;
                    } else if (isTie()) {
                        System.out.println("\nIt's a tie!");
                        display();
                        winner = true;
                    }
                }
                turn++;
                if (currentPlayer.equals("X")) {
                    currentPlayer = "O";
                } else if (currentPlayer.equals("O")) {
                    currentPlayer = "X";
                }
            }
            cont = SafeInput.getYNConfirm(in, "Would you like to play again?");
        }

    }

    private static void clearBoard() {
        for (int i = 0; i < TicTacToe.ROW; i++) {
            for (int j = 0; j < TicTacToe.COL; j++) {
                TicTacToe.board[i][j] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\n  1   2   3");

        System.out.println("1 " + TicTacToe.board[0][0] + " | " + TicTacToe.board[0][1] + " | " + TicTacToe.board[0][2]);
        System.out.println("  ---------");
        System.out.println("2 " + TicTacToe.board[1][0] + " | " + TicTacToe.board[1][1] + " | " + TicTacToe.board[1][2]);
        System.out.println("  ---------");
        System.out.println("3 " + TicTacToe.board[2][0] + " | " + TicTacToe.board[2][1] + " | " + TicTacToe.board[2][2]);
    }

    private static boolean isValidMove(int row, int col) {
        if (TicTacToe.board[row][col] == " ") {
            return true;
        } else  {
            return false;
        }
    }

    private static boolean isWin(String player) {
        if (isColWin(player) || isRowWin(player) || isDiagnalWin(player)) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < TicTacToe.COL; c++) {
            if (TicTacToe.board[0][c].equals(player) && TicTacToe.board[1][c].equals(player) && TicTacToe.board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < TicTacToe.ROW; r++) {
            if (TicTacToe.board[r][0].equals(player) && TicTacToe.board[r][1].equals(player) && TicTacToe.board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        if (((TicTacToe.board[0][0].equals(player) && TicTacToe.board[2][2].equals(player)) || (TicTacToe.board[0][2].equals(player) && TicTacToe.board[2][0].equals(player))) && TicTacToe.board[1][1].equals(player)) {
            return true;
        } else  {
            return false;
        }
    }

    private static boolean isTie() {
        if (isWin("X") || isWin("O")) {
            return false;
        }
        for (int i = 0; i < TicTacToe.ROW; i++) {
            for (int j = 0; j < TicTacToe.COL; j++) {
                if (TicTacToe.board[i][j].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }
}
