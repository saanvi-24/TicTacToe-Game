package org.example;
class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // 🔹 UC9: Check Winner
    static boolean checkWin(char symbol) {

        // ✅ Check Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                    board[i][1] == symbol &&
                    board[i][2] == symbol) {
                return true;
            }
        }

        // ✅ Check Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == symbol &&
                    board[1][j] == symbol &&
                    board[2][j] == symbol) {
                return true;
            }
        }

        // ✅ Check Diagonal (Top-left to Bottom-right)
        if (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol) {
            return true;
        }

        // ✅ Check Diagonal (Top-right to Bottom-left)
        if (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol) {
            return true;
        }

        return false; // ❌ No win found
    }

    public static void main(String[] args) {

        // Example test
        board[0][0] = 'X';
        board[0][1] = 'X';
        board[0][2] = 'X';

        if (checkWin('X')) {
            System.out.println("X wins!");
        } else {
            System.out.println("No winner yet.");
        }
    }
}