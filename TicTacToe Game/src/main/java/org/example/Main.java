package org.example;
import java.util.Random;

class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // 🔹 Place move (reuse from UC6)
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // 🔹 Validate move (reuse from UC5)
    static boolean isValidMove(int row, int col) {
        return board[row][col] == ' ';
    }

    // 🔹 Convert slot (1–9) to row & column
    static int[] convertSlot(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // 🔹 UC7: Computer random move
    static void computerMove() {
        Random rand = new Random();
        int slot;
        int row, col;

        while (true) {
            slot = rand.nextInt(9) + 1;  // generate 1–9

            int[] pos = convertSlot(slot);
            row = pos[0];
            col = pos[1];

            if (isValidMove(row, col)) {
                placeMove(row, col, 'O');  // place computer move
                System.out.println("Computer chose slot: " + slot);
                break;  // exit loop after valid move
            }
        }
    }

    // 🔹 Print board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Example: Computer makes a move
        computerMove();

        // Show updated board
        printBoard();
    }
}