package com.mycompany.sudokutask2;

import java.io.Serializable;

public class SudokuBox extends SudokuModel implements Serializable, Cloneable {

    private int amount = 0;


    public Boolean verify(SudokuBoard sudokuBoard, int row, int col, int num) {


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (sudokuBoard.getArgument(row + i,col + j) == num) {
                    amount++;
                }
            }
            if (amount >= 2) {
                amount = 0;
                return false;
            }

        }
        amount = 0;

        return true;

    }

    @Override
    public SudokuBox clone() {
        SudokuBox clone = (SudokuBox) super.clone();
        // TODO: copy mutable state here, so the clone can't change the internals of the original
        return clone;
    }
}
