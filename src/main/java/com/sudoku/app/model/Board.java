package com.sudoku.app.model;

/**
 * Represents the 9x9 board.
 */
public class Board {
    public static final int SIZE = 9;
    private final Cell[][] grid;

    public Board() {
        this.grid = new Cell[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                grid[row][column] = new Cell(0, false);
            }
        }
    }

    public void setCell(int row, int col, int value, boolean preFilled) {
        validateIndices(row, col);
        grid[row][col] = new Cell(value, preFilled);
    }

    public void updateCellValue(int row, int col, int value) {
        validateIndices(row, col);
        grid[row][col].setValue(value);
    }

    public void clearCell(int row, int col) {
        validateIndices(row, col);
        grid[row][col].clear();
    }

    public Cell getCell(int row, int col) {
        validateIndices(row, col);
        return grid[row][col];
    }

    public int getCellValue(int row, int col) {
        validateIndices(row, col);
        return grid[row][col].getValue();
    }

    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Converts the current board state to a raw 2D integer array.
     */
    public int[][] gridToRawIntArray() {
        int[][] rawValues = new int[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                rawValues[row][col] = grid[row][col].getValue();
            }
        }
        return rawValues;
    }

    private void validateIndices(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            // adding as a internal guard rail
            throw new IndexOutOfBoundsException("Row and column indices must be between 0 and " + (SIZE - 1));
        }
    }
}
