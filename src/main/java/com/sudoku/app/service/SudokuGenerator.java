package com.sudoku.app.service;

import com.sudoku.app.model.Board;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Generates puzzle.
 */
public class SudokuGenerator {
    private final Random random = new Random();
    private int[][] solution;

    public Board generate(int preFilledCount) {
        if (preFilledCount < 0 || preFilledCount > Board.SIZE * Board.SIZE) {
            // interna; guard rail
            throw new IllegalArgumentException("preFilledCount must be between 0 and " + (Board.SIZE * Board.SIZE));
        }

        Board board = new Board();
        solution = new int[Board.SIZE][Board.SIZE];

        // 1. Generate a full valid board
        fillBoard(solution);

        // 2. Add correct values to random positios of game board
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < Board.SIZE * Board.SIZE; i++) {
            positions.add(i);
        }
        Collections.shuffle(positions, random);

        for (int i = 0; i < Board.SIZE * Board.SIZE; i++) {
            int pos = positions.get(i);

            // 0 -> [0,0]
            // 80 -> [8, 8]
            // 12 -> [1, 3]
            int row = pos / Board.SIZE;
            int col = pos % Board.SIZE;

            if (i < (Board.SIZE * Board.SIZE - preFilledCount)) {
                board.setCell(row, col, 0, false);
            } else {
                board.setCell(row, col, solution[row][col], true);
            }
        }

        return board;
    }

    private boolean fillBoard(int[][] grid) {
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (grid[row][col] == 0) {
                    List<Integer> numbers = new ArrayList<>();
                    for (int i = 1; i <= 9; i++)
                        numbers.add(i);
                    Collections.shuffle(numbers, random);

                    for (int num : numbers) {
                        if (SudokuValidator.isSafe(grid, row, col, num)) {
                            grid[row][col] = num;
                            if (fillBoard(grid))
                                return true;
                            grid[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public int[][] getSolution() {
        return solution;
    }
}
