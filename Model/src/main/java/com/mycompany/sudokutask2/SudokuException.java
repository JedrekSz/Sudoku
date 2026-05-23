package com.mycompany.sudokutask2;

public class SudokuException extends RuntimeException {
    public SudokuException(String message, Throwable cause) {
        super(message, cause);
    }

    public SudokuException(String message) {
        super(message);
    }
}