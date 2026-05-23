package com.mycompany.sudokutask2;

import java.io.Serializable;

public class SudokuBoardDecorator implements Serializable {
    private SudokuBoard sudokuBoard;
    private boolean[][] editableFields;

    public SudokuBoardDecorator(SudokuBoard board, boolean[][] editableFields) {
        this.sudokuBoard = board;
        this.editableFields = editableFields;
    }

    public SudokuBoard getSudokuBoard() {
        return sudokuBoard;
    }

    public boolean[][] getEditableFields() {
        return editableFields;
    }
}
