package com.mycompany.sudokutask2;


import java.io.Serializable;

public class SudokuColumn extends SudokuModel implements Cloneable, Serializable {

    private int amount = 0;
    SudokuBoard sudokuBoard = new SudokuBoard();

    public Boolean verify(SudokuBoard sudokuBoard,int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (sudokuBoard.getArgument(i,col) == num) {
                amount++;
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
    public SudokuColumn clone() {
        SudokuColumn clone = (SudokuColumn) super.clone();
        // TODO: copy mutable state here, so the clone can't change the internals of the original
        return clone;
    }
}
