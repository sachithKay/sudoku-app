package com.sudoku.app.service;

import com.sudoku.app.model.Board;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SudokuValidatorTest {
    private Board board;
    private SudokuValidator validator;
    private MessageService messageService;

    @BeforeEach
    public void setUp() {
        board = new Board();
        messageService = new MessageService();
        validator = new SudokuValidator(messageService);
    }

    @Test
    public void testValidEmptyBoard() {
        List<String> violations = validator.validate(board);
        assertTrue(violations.isEmpty(), "Empty board should have no violations.");
    }

    @Test
    public void testRowViolation() {
        board.updateCellValue(0, 0, 5);
        board.updateCellValue(0, 5, 5);
        List<String> violations = validator.validate(board);
        assertFalse(violations.isEmpty());
        String expected = messageService.getMessage("violation.row", 5, 'A');
        assertTrue(violations.stream().anyMatch(v -> v.equals(expected)));
    }

    @Test
    public void testColumnViolation() {
        board.updateCellValue(0, 0, 5);
        board.updateCellValue(5, 0, 5);
        List<String> violations = validator.validate(board);
        assertFalse(violations.isEmpty());
        String expected = messageService.getMessage("violation.column", 5, 1);
        assertTrue(violations.stream().anyMatch(v -> v.equals(expected)));
    }
}
