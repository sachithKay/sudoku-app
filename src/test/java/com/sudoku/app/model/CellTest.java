package com.sudoku.app.model;

import com.sudoku.app.error.InvalidActionException;
import com.sudoku.app.error.InvalidMoveException;
import com.sudoku.app.error.InvalidValueException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

    @Test
    public void testInitializationAndGetters() {
        Cell emptyCell = new Cell(0, false);
        assertEquals(0, emptyCell.getValue());
        assertFalse(emptyCell.isPreFilled());
        assertTrue(emptyCell.isEmpty());

        Cell preFilledCell = new Cell(5, true);
        assertEquals(5, preFilledCell.getValue());
        assertTrue(preFilledCell.isPreFilled());
        assertFalse(preFilledCell.isEmpty());
    }

    @Test
    public void testSetValueValid() {
        Cell cell = new Cell(0, false);
        cell.setValue(5);
        assertEquals(5, cell.getValue());
    }

    @Test
    public void testSetValueInvalidRangeThrowsException() {
        Cell cell = new Cell(0, false);
        assertThrows(InvalidValueException.class, () -> cell.setValue(-1));
        assertThrows(InvalidValueException.class, () -> cell.setValue(10));
    }

    @Test
    public void testSetValuePrefilledThrowsException() {
        Cell preFilledCell = new Cell(5, true);
        assertThrows(InvalidMoveException.class, () -> preFilledCell.setValue(6));
    }

    @Test
    public void testClearValid() {
        Cell cell = new Cell(5, false);
        assertFalse(cell.isEmpty());
        cell.clear();
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getValue());
    }

    @Test
    public void testClearPrefilledThrowsException() {
        Cell preFilledCell = new Cell(5, true);
        assertThrows(InvalidActionException.class, preFilledCell::clear);
    }

    @Test
    public void testToString() {
        Cell emptyCell = new Cell(0, false);
        assertEquals("_", emptyCell.toString());

        Cell filledCell = new Cell(5, false);
        assertEquals("5", filledCell.toString());
    }
}
