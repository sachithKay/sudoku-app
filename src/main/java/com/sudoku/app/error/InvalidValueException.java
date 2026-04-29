package com.sudoku.app.error;

public class InvalidValueException extends InvalidActionException {
    public InvalidValueException(String message) {
        super(message);
    }

}
