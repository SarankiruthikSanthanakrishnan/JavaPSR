package Day9;

import java.util.Scanner;
import java.util.Random;

public class TecTacToe {
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    // Main menu and mode selection
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("       TIC TAC TOE GAME          ");
        System.out.println("=================================");
        System.out.println("1. User vs User");
        System.out.println("2. User vs Computer");
        System.out.print("Choose mode (1 or 2): ");
        int mode = sc.nextInt();

        if (mode == 1) {
            playUserVsUser();
        } else {
            playUserVsComputer();
        }
    }

    // Clear the board
    static void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    // Print board
    static void printBoard() {
        System.out.println();
        System.out.println("    1   2   3");
        System.out.println("  +---+---+---+");
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " | ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("  +---+---+---+");
        }
        System.out.println();
    }

    // Check winner or draw
    static char checkWinner() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                    board[0][j] == board[1][j] &&
                    board[1][j] == board[2][j]) {
                return board[0][j];
            }
        }

        if (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) {
            return board[0][0];
        }

        if (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {
            return board[0][2];
        }

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return ' ';

        return 'D';
    }

    // Validate move
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                board[row][col] == ' ';
    }

    // Place symbol on board
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Read valid human move
    static int[] getUserMove(char symbol) {
        while (true) {
            System.out.print("Player " + symbol + ", enter row and column (1-3): ");
            int row = sc.nextInt() - 1;
            int col = sc.nextInt() - 1;

            if (isValidMove(row, col)) {
                return new int[] { row, col };
            }
            System.out.println("Invalid move! Try again.");
        }
    }

    // Find winning cell for given symbol
    static int[] findWinningMove(char symbol) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = symbol;
                    char result = checkWinner();
                    board[i][j] = ' ';
                    if (result == symbol) {
                        return new int[] { i, j };
                    }
                }
            }
        }
        return null;
    }

    // Decide computer move
    static int[] getComputerMove(char aiSymbol, char humanSymbol) {
        int[] move = findWinningMove(aiSymbol);
        if (move != null)
            return move;

        move = findWinningMove(humanSymbol);
        if (move != null)
            return move;

        if (board[1][1] == ' ')
            return new int[] { 1, 1 };

        Random rand = new Random();
        while (true) {
            int r = rand.nextInt(3);
            int c = rand.nextInt(3);
            if (board[r][c] == ' ')
                return new int[] { r, c };
        }
    }

    // Run User vs User game
    static void playUserVsUser() {
        resetBoard();
        char current = 'X';

        while (true) {
            printBoard();

            int[] move = getUserMove(current);
            placeMove(move[0], move[1], current);

            char result = checkWinner();
            if (result == 'X' || result == 'O') {
                printBoard();
                System.out.println("Player " + result + " wins!");
                break;
            }
            if (result == 'D') {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            current = (current == 'X') ? 'O' : 'X';
        }
    }

    // Run User vs Computer game
    static void playUserVsComputer() {
        resetBoard();
        char human = 'X';
        char ai = 'O';
        char current = 'X';

        while (true) {
            printBoard();

            int[] move;
            if (current == human) {
                move = getUserMove(human);
            } else {
                move = getComputerMove(ai, human);
                System.out.println("Computer plays at row " + (move[0] + 1) +
                        ", col " + (move[1] + 1));
            }

            placeMove(move[0], move[1], current);

            char result = checkWinner();
            if (result == human) {
                printBoard();
                System.out.println("You win!");
                break;
            }
            if (result == ai) {
                printBoard();
                System.out.println("Computer wins!");
                break;
            }
            if (result == 'D') {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            current = (current == human) ? ai : human;
        }
    }
}
