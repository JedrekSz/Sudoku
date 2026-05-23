package com.mycompany.sudokutask2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SudokuBoardListenerTest {

    private SudokuBoard sudokuBoard = new SudokuBoard();

    @Test
    void testBoardValid() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        SudokuField dos = new SudokuField();
        dos.setFieldValue(2);
        SudokuField tres = new SudokuField();
        tres.setFieldValue(3);
        sudokuBoard.setList(0,0,uno);
        sudokuBoard.setList(0,1,dos);
        sudokuBoard.setList(0,2,tres);

        assertTrue(sudokuBoard.checkPlane(),"Valid");



    }

    @Test
    void testBoardInvalidAfterDuplicateInRow() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(7);
        SudokuField dos = new SudokuField();
        dos.setFieldValue(7);
        sudokuBoard.setList(1, 0, uno);
        sudokuBoard.setList(1, 1, dos);

        assertFalse(sudokuBoard.checkPlane(), "Duplikat w rzędzie powinien dać niepoprawną planszę");
    }


}
