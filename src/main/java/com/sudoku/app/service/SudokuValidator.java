package com.sudoku.app.service;

import com.sudoku.app.model.Board;
import java.util.ArrayList;
import java.util.List;

/**
 * Validates Sudoku rules for the board.
 */
public class SudokuValidator {

    private final MessageService messageService;

    public SudokuValidator(MessageService msg) {
        this.messageService = msg;
    }

    /**
     * Validates the entire board for rule violations.
     */
    public List<String> validate(Board board) {
        List<String> violations = new ArrayList<>();
        for (int i = 0; i < Board.SIZE; i++) {
            checkRow(board, i, violations);
            checkColumn(board, i, violations);
        }
        checkSubgrids(board, violations);
        return violations;
    }

    public static boolean isSafe(int[][] grid, int row, int col, int value) {
        if (value == 0)
            return true;

        for (int i = 0; i < Board.SIZE; i++) {
            // check row safety
            if (i != col && grid[row][i] == value) {
                return false;
            }
            // check column safet
            if (i != row && grid[i][col] == value) {
                return false;

            }
        }

        // check subgrid 3x3 safety
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if ((r != row || c != col) && grid[r][c] == value)
                    return false;
            }
        }
        return true;
    }

    private void checkRow(Board board, int row, List<String> violations) {
        boolean[] seen = new boolean[10];
        for (int col = 0; col < Board.SIZE; col++) {
            int val = board.getCellValue(row, col);
            if (val != 0) {
                if (seen[val]) {
                    violations.add(messageService.getMessage("violation.row", val, (char) ('A' + row)));
                    return;
                }
                seen[val] = true;
            }
        }
    }

    private void checkColumn(Board board, int col, List<String> violations) {
        boolean[] seen = new boolean[10];
        for (int row = 0; row < Board.SIZE; row++) {
            int val = board.getCellValue(row, col);
            if (val != 0) {
                if (seen[val]) {
                    violations.add(messageService.getMessage("violation.column", val, (col + 1)));
                    return;
                }
                seen[val] = true;
            }
        }
    }

    private void checkSubgrids(Board board, List<String> violations) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int startRow = r * 3;
                int startCol = c * 3;
                if (hasSubgridViolation(board, startRow, startCol)) {
                    String coord = "" + (char) ('A' + startRow) + (startCol + 1);
                    violations.add(messageService.getMessage("violation.subgrid_generic", coord));
                }
            }
        }
    }

    private boolean hasSubgridViolation(Board board, int startRow, int startCol) {
        boolean[] seen = new boolean[10];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int val = board.getCellValue(startRow + row, startCol + col);
                if (val != 0) {
                    if (seen[val])
                        return true;
                    seen[val] = true;
                }
            }
        }
        return false;
    }
}
