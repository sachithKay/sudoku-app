package com.sudoku.app.view;

import com.sudoku.app.model.Board;

/**
 * Handles the visual representation of the Sudoku board in the console.
 */
public class BoardRenderer {

    /**
     * Prints the Sudoku board to the standard output.
     * @param board The board to render.
     */
    public void render(Board board) {
        System.out.print("    ");
        for (int col = 1; col <= 9; col++) {
            System.out.print(col + " ");
        }
        System.out.println();

        for (int row = 0; row < 9; row++) {
            System.out.print("  " + (char) ('A' + row) + " ");
            for (int col = 0; col < 9; col++) {
                System.out.print(board.getCell(row, col).toString() + " ");
            }
            System.out.println();
        }
    }
}
