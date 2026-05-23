package com.mycompany.sudokutask2;

import java.io.Serializable;

public class SudokuModel implements Serializable, Cloneable {
    public boolean verify() {
        return true;
    }

    @Override
    public SudokuModel clone() {
        try {
            return (SudokuModel) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
