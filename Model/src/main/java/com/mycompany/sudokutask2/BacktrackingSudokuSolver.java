package com.mycompany.sudokutask2;

import java.io.Serializable;

public class BacktrackingSudokuSolver implements SudokuSolver, Serializable, Cloneable {
    private SudokuBoard boarding;

    private boolean solveRecursive(int row, int col) {
        if (row == 9) {
            return true;
        }

        if (col == 9) {
            return solveRecursive(row + 1, 0);
        }

        if (boarding.getArgument(row, col) != 0) {
            return solveRecursive(row, col + 1);
        }

        for (int num = 1; num <= 9; num++) {
            if (boarding.canPlace(row, col, num)) {
                SudokuField field = new SudokuField();
                field.setFieldValue(num);
                boarding.setList(row, col, field);

                if (solveRecursive(row, col + 1)) {
                    return true;
                }


                SudokuField resetField = new SudokuField();
                resetField.setFieldValue(0);
                boarding.setList(row, col, resetField);
            }
        }

        return false;
    }

    @Override
    public boolean solveSudoku(SudokuBoard boarding) {
        this.boarding = boarding;
        return solveRecursive(0, 0);
    }

    @Override
    public BacktrackingSudokuSolver clone() {
        try {
            BacktrackingSudokuSolver clone = (BacktrackingSudokuSolver) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
