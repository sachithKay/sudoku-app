package com.sudoku.app.service;

import com.sudoku.app.error.InvalidActionException;
import com.sudoku.app.error.InvalidMoveException;
import com.sudoku.app.error.InvalidValueException;
import com.sudoku.app.model.Board;
import java.util.List;

/**
 * Service to manage game state and actions.
 */
public class GameService {
    private final Board board;
    private final int[][] solution;
    private final SudokuValidator validator;
    private final MessageService messageService;

    /**
     * Constructs a service with injected dependencies.
     */
    public GameService(SudokuGenerator generator, SudokuValidator validator, MessageService msg, int preFilledCount) {
        this.validator = validator;
        this.messageService = msg;
        this.board = generator.generate(preFilledCount);
        this.solution = generator.getSolution();
    }

    public Board getBoard() {
        return board;
    }

    public String handleMove(int row, int col, int value) {
        try {
            board.updateCellValue(row, col, value);
            return messageService.getMessage("move.accepted");
        } catch (InvalidMoveException e) {
            String coord = "" + (char) ('A' + row) + (col + 1);
            return messageService.getMessage("error.prefilled", coord);
        } catch (InvalidValueException e) {
            return messageService.getMessage("error.invalid_value");
        }
    }

    public String handleClear(int row, int col) {
        try {
            board.clearCell(row, col);
            return messageService.getMessage("move.cleared");
        } catch (InvalidActionException e) {
            String coord = "" + (char) ('A' + row) + (col + 1);
            return messageService.getMessage("error.prefilled_action", coord);
        }
    }

    public String getHint() {
        for (int i = 0; i < Board.SIZE; i++) {
            for (int j = 0; j < Board.SIZE; j++) {
                if (board.getCellValue(i, j) == 0) {
                    int val = solution[i][j];
                    String coord = "" + (char) ('A' + i) + (j + 1);
                    return messageService.getMessage("move.hint", coord, val);
                }
            }
        }
        return messageService.getMessage("move.no_hints");
    }

    public List<String> checkValidity() {
        return validator.validate(board);
    }

    public boolean isGameOver() {
        if (!board.isFull())
            return false;
        for (int i = 0; i < Board.SIZE; i++) {
            for (int j = 0; j < Board.SIZE; j++) {
                if (board.getCellValue(i, j) != solution[i][j])
                    return false;
            }
        }
        return true;
    }
}
