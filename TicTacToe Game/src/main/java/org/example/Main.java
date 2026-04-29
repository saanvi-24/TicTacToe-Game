package org.example;
class TicTacToe {

    // 3x3 board
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // 🔹 Method to place move
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;  // update board
    }

    // 🔹 Method to print board
    static void printBoard() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Example moves
        placeMove(0, 0, 'X'); // Player move
        placeMove(1, 1, 'O'); // Computer move

        // Display updated board
        printBoard();
    }
}