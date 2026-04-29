package com.sudoku.app.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board();
    }

    @Test
    public void testBoardInitialization() {
        assertFalse(board.isFull());
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                assertEquals(0, board.getCellValue(row, col));
            }
        }
    }

    @Test
    public void testSetAndGetCell() {
        board.setCell(0, 0, 5, true);
        assertEquals(5, board.getCellValue(0, 0));
        assertThrows(Exception.class, () -> board.updateCellValue(0, 0, 6)); // Cannot update pre-filled
    }

    @Test
    public void testUpdateCellValue() {
        board.setCell(1, 1, 0, false);
        board.updateCellValue(1, 1, 9);
        assertEquals(9, board.getCellValue(1, 1));
    }

    @Test
    public void testClearCell() {
        board.setCell(2, 2, 7, false);
        assertEquals(7, board.getCellValue(2, 2));
        board.clearCell(2, 2);
        assertEquals(0, board.getCellValue(2, 2));
    }

    @Test
    public void testValidateIndicesThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCellValue(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCellValue(0, 9));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(9, 9, 1, false));
    }

    @Test
    public void testIsFull() {
        assertFalse(board.isFull());
        // Fill the board
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                board.setCell(row, col, 1, false);
            }
        }
        assertTrue(board.isFull());
    }

    @Test
    public void testGridToRawIntArray() {
        board.setCell(0, 0, 5, false);
        board.setCell(8, 8, 9, true);

        int[][] raw = board.gridToRawIntArray();
        assertEquals(5, raw[0][0]);
        assertEquals(9, raw[8][8]);
        assertEquals(0, raw[1][1]);
    }
}
