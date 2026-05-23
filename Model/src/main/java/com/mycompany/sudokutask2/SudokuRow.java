package com.mycompany.sudokutask2;

import java.io.Serializable;

public class SudokuRow extends SudokuModel implements Cloneable, Serializable {

    private int amount = 0;
    SudokuBoard sudokuBoard = new SudokuBoard();

    public Boolean verify(SudokuBoard sudokuBoard,int row, int num) {

        for (int i = 0; i < 9; i++) {
            if (sudokuBoard.getArgument(row,i) == num) {
                amount++;
            }
            if (amount > 1) {
                amount = 0;
                return false;
            }
        }
        amount = 0;

        return true;
    }

    @Override
    public SudokuRow clone() {
        SudokuRow clone = (SudokuRow) super.clone();
        // TODO: copy mutable state here, so the clone can't change the internals of the original
        return clone;
    }
}
