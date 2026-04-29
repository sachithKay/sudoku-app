package com.sudoku.app.service;

import com.sudoku.app.model.Board;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SudokuGeneratorTest {

    @Test
    public void testGenerateFilledCount() {
        SudokuGenerator generator = new SudokuGenerator();
        int preFilledCount = 30;
        Board board = generator.generate(preFilledCount);
        
        int count = 0;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCellValue(r, c) != 0) {
                    count++;
                    assertTrue(board.getCell(r, c).isPreFilled());
                }
            }
        }
        assertEquals(preFilledCount, count);
    }

    @Test
    public void testGenerateValidity() {
        SudokuGenerator generator = new SudokuGenerator();
        generator.generate(30);
        int[][] solution = generator.getSolution();
        
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                int val = solution[r][c];
                assertTrue(val >= 1 && val <= 9);
                // Ensure it's valid according to rules
                // We zero out the cell temporarily to check if the value is safe
                int temp = solution[r][c];
                solution[r][c] = 0;
                assertTrue(SudokuValidator.isSafe(solution, r, c, temp));
                solution[r][c] = temp;
            }
        }
    }

    @Test
    public void testGenerateBoundaryCountFull() {
        SudokuGenerator generator = new SudokuGenerator();
        Board board = generator.generate(Board.SIZE * Board.SIZE);
        
        int count = 0;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCell(r, c).isPreFilled()) count++;
            }
        }
        assertEquals(81, count);
    }

    @Test
    public void testGenerateBoundaryCountEmpty() {
        SudokuGenerator generator = new SudokuGenerator();
        Board board = generator.generate(0);
        
        int count = 0;
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                if (board.getCell(r, c).isPreFilled()) count++;
            }
        }
        assertEquals(0, count);
    }

    @Test
    public void testGenerateNegativeCountThrowsException() {
        SudokuGenerator generator = new SudokuGenerator();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            generator.generate(-1);
        });
        assertTrue(exception.getMessage().contains("preFilledCount must be between 0"));
    }

    @Test
    public void testGenerateExcessiveCountThrowsException() {
        SudokuGenerator generator = new SudokuGenerator();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            generator.generate(82);
        });
        assertTrue(exception.getMessage().contains("preFilledCount must be between 0"));
    }
}
