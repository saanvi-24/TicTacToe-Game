package org.example;
import java.util.Random;

import java.util.Random;
import java.util.Scanner;

class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // 🔹 Place Move
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // 🔹 Validate Move
    static boolean isValidMove(int row, int col) {
        return board[row][col] == ' ';
    }

    // 🔹 Convert Slot (1–9)
    static int[] convertSlot(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // 🔹 Check Draw
    static boolean isBoardFull() {
        for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++) {
                if(board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }

    // 🔹 Simple Win Check
    static boolean checkWin(char s) {
        // rows
        for(int i=0;i<3;i++)
            if(board[i][0]==s && board[i][1]==s && board[i][2]==s)
                return true;

        // columns
        for(int j=0;j<3;j++)
            if(board[0][j]==s && board[1][j]==s && board[2][j]==s)
                return true;

        // diagonals
        if(board[0][0]==s && board[1][1]==s && board[2][2]==s)
            return true;

        if(board[0][2]==s && board[1][1]==s && board[2][0]==s)
            return true;

        return false;
    }

    // 🔹 Computer Move (UC7)
    static void computerMove() {
        Random rand = new Random();

        while(true) {
            int slot = rand.nextInt(9) + 1;
            int[] pos = convertSlot(slot);
            int row = pos[0];
            int col = pos[1];

            if(isValidMove(row, col)) {
                placeMove(row, col, 'O');
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // 🔹 Print Board
    static void printBoard() {
        for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
    }

    // 🔷 UC8: Game Loop
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean gameOver = false;
        char currentPlayer = 'X'; // player starts

        while(!gameOver) {

            printBoard();

            if(currentPlayer == 'X') {
                // 🔹 Human Move
                System.out.print("Enter slot (1-9): ");
                int slot = sc.nextInt();

                int[] pos = convertSlot(slot);
                int row = pos[0];
                int col = pos[1];

                if(isValidMove(row, col)) {
                    placeMove(row, col, 'X');
                } else {
                    System.out.println("Invalid move! Try again.");
                    continue; // repeat same turn
                }

            } else {
                // 🔹 Computer Move
                computerMove();
            }

            // 🔹 Check Win
            if(checkWin(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            }

            // 🔹 Check Draw
            else if(isBoardFull()) {
                printBoard();
                System.out.println("Game is a draw!");
                gameOver = true;
            }

            // 🔹 Switch Turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        sc.close();
    }
}