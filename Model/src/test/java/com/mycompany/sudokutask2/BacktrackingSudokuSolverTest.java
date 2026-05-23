package com.mycompany.sudokutask2;

import org.junit.jupiter.api.Test;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import static org.junit.jupiter.api.Assertions.*;

public class BacktrackingSudokuSolverTest {

    @Test
    void testSolverActuallySolves() {
        SudokuBoard board = new SudokuBoard();
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        board.fillBoard();
        assertTrue(solver.solveSudoku(board));
    }

    @Test
    void testSolverSolvesSimpleBoard() {
        SudokuBoard board = new SudokuBoard();
        SudokuBoard sudokuBoard = new SudokuBoard();

        SudokuField uno = new SudokuField();
        SudokuField dos = new SudokuField();
        SudokuField tres = new SudokuField();
        uno.setFieldValue(5);
        dos.setFieldValue(3);
        tres.setFieldValue(6);


        sudokuBoard.setList(0,0,uno);
        sudokuBoard.setList(1,1,dos);
        sudokuBoard.setList(2,2,tres);

        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        boolean solved = solver.solveSudoku(board);

        assertTrue(solved);
    }


    @Test
    void testSolverSolvesCorrectly() {
        SudokuBoard board = new SudokuBoard();
        board.fillBoard();

        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        boolean solved = solver.solveSudoku(board);

        assertTrue(solved, "Will be working... probably");
    }


    @Test
    void CloneBacktrackTest() {
        //Jacoco Enjoyer
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        BacktrackingSudokuSolver shmilber;
        try {
            shmilber = solver.clone();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertNotNull(shmilber);
    }


}
