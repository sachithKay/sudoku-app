package com.sudoku.app.model;

import com.sudoku.app.error.InvalidActionException;
import com.sudoku.app.error.InvalidMoveException;
import com.sudoku.app.error.InvalidValueException;

/**
 * Represents a single cell in the grid.
 */
public class Cell {
    private int value;
    private final boolean preFilled;

    public Cell(int value, boolean preFilled) {
        this.value = value;
        this.preFilled = preFilled;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (preFilled) {
            throw new InvalidMoveException("Cannot modify a pre-filled cell.");
        }
        if (value < 0 || value > 9) {
            throw new InvalidValueException("Value must be between 0 and 9.");
        }
        this.value = value;
    }

    public boolean isPreFilled() {
        return preFilled;
    }

    public boolean isEmpty() {
        return value == 0;
    }

    public void clear() {
        if (preFilled) {
            throw new InvalidActionException("Cannot clear a pre-filled cell.");
        }
        this.value = 0;
    }

    @Override
    public String toString() {
        return isEmpty() ? "_" : String.valueOf(value);
    }
}
