package com.mycompany.sudokudao;

import com.mycompany.sudokutask2.SudokuException;

public class DaoException extends SudokuException {
    public DaoException(String message, Throwable cause) {
        super(message, cause);
    }

    public DaoException(String message) {
        super(message);
    }

}