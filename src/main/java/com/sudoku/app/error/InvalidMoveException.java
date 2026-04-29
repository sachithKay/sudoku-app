package com.sudoku.app.error;

public class InvalidMoveException extends InvalidActionException {

    public InvalidMoveException(String error) {
        super(error);
    }
}
