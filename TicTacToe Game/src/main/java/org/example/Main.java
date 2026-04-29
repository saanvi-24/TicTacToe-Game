package org.example;
class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // 🔹 Check Draw
    static boolean isDraw() {

        // Step 1: Check if any empty cell exists
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {
                    return false; // still moves left → not draw
                }
            }
        }

        // Step 2: If board is full, check no winner
        if (!checkWin('X') && !checkWin('O')) {
            return true; // draw condition met
        }

        return false;
    }

    // 🔹 Reuse UC9 method
    static boolean checkWin(char symbol) {

        // rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                    board[i][1] == symbol &&
                    board[i][2] == symbol)
                return true;
        }

        // columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == symbol &&
                    board[1][j] == symbol &&
                    board[2][j] == symbol)
                return true;
        }

        // diagonals
        if (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol)
            return true;

        return false;
    }

    public static void main(String[] args) {

        // Example: Fill board with no winner
        board = new char[][] {
                {'X','O','X'},
                {'X','O','O'},
                {'O','X','X'}
        };

        if (isDraw()) {
            System.out.println("Game is a Draw!");
        } else {
            System.out.println("Game is not a draw.");
        }
    }
}