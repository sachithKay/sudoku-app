package com.sudoku.app.service;

import com.sudoku.app.model.Board;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class GameServiceTest {
    private GameService gameService;
    private MessageService messageService;

    @BeforeEach
    public void setUp() {
        messageService = new MessageService();
        SudokuGenerator generator = new SudokuGenerator();
        SudokuValidator validator = new SudokuValidator(messageService);
        gameService = new GameService(generator, validator, messageService, 30);
    }

    @Test
    public void testHandleValidMove() {
        Board board = gameService.getBoard();
        // Find an empty cell
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) == 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        String result = gameService.handleMove(row, col, 5);
        assertEquals(messageService.getMessage("move.accepted"), result);
        assertEquals(5, board.getCellValue(row, col));
    }

    @Test
    public void testHandleInvalidMoveOnPreFilled() {
        Board board = gameService.getBoard();
        // Find a pre-filled cell
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) != 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        String result = gameService.handleMove(row, col, 5);
        String coord = "" + (char) ('A' + row) + (col + 1);
        assertEquals(messageService.getMessage("error.prefilled", coord), result);
    }

    @Test
    public void testGetHint() {
        String hint = gameService.getHint();
        assertTrue(hint.startsWith("Hint: Cell"));
    }

    @Test
    public void testCheckValidity() {
        List<String> violations = gameService.checkValidity();
        // Initial board it should be empty of violations.
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testHandleMoveInvalidValue() {
        Board board = gameService.getBoard();
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) == 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        String result = gameService.handleMove(row, col, 10);
        assertEquals(messageService.getMessage("error.invalid_value"), result);

        result = gameService.handleMove(row, col, -1);
        assertEquals(messageService.getMessage("error.invalid_value"), result);
    }

    @Test
    public void testHandleClearValid() {
        Board board = gameService.getBoard();
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) == 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        gameService.handleMove(row, col, 5);
        assertEquals(5, board.getCellValue(row, col));

        String result = gameService.handleClear(row, col);
        assertEquals(messageService.getMessage("move.cleared"), result);
        assertEquals(0, board.getCellValue(row, col));
    }

    @Test
    public void testHandleClearPreFilled() {
        Board board = gameService.getBoard();
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) != 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        String result = gameService.handleClear(row, col);
        String coord = "" + (char) ('A' + row) + (col + 1);
        assertEquals(messageService.getMessage("error.prefilled_action", coord), result);
    }

    @Test
    public void testGetHintNoEmptyCells() {
        GameService fullGameService = new GameService(new SudokuGenerator(), new SudokuValidator(messageService),
                messageService, 81);
        String hint = fullGameService.getHint();
        assertEquals(messageService.getMessage("move.no_hints"), hint);
    }

    @Test
    public void testCheckValidityWithViolations() {
        Board board = gameService.getBoard();
        // Force a violation by placing the same number in an empty row and adjacent
        // column
        int emptyRow = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            if (board.getCellValue(r, 0) == 0 && board.getCellValue(r, 1) == 0) {
                emptyRow = r;
                break;
            }
        }

        if (emptyRow != -1) {
            gameService.handleMove(emptyRow, 0, 5);
            gameService.handleMove(emptyRow, 1, 5);

            List<String> violations = gameService.checkValidity();
            assertFalse(violations.isEmpty());
            assertTrue(violations.stream().anyMatch(v -> v.contains(String.valueOf(5))));
        }
    }

    @Test
    public void testIsGameOverNegativeNotFull() {
        assertFalse(gameService.isGameOver());
    }

    @Test
    public void testIsGameOverPositive() {
        GameService fullGameService = new GameService(new SudokuGenerator(), new SudokuValidator(messageService),
                messageService, 81);
        assertTrue(fullGameService.isGameOver());
    }

    @Test
    public void testIsGameOverNegativeFullButIncorrect() {
        GameService almostFullGameService = new GameService(new SudokuGenerator(), new SudokuValidator(messageService),
                messageService, 80);
        Board board = almostFullGameService.getBoard();
        int row = -1, col = -1;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) == 0) {
                    row = r;
                    col = c;
                    break;
                }
            }
            if (row != -1)
                break;
        }

        int incorrectValue = almostFullGameService.getHint().contains("= 1") ? 2 : 1;
        almostFullGameService.handleMove(row, col, incorrectValue);

        assertFalse(almostFullGameService.isGameOver());
    }
}
