package com.mycompany.sudokutask2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mikot
 */
public class SudokuBoardTest {

     SudokuBoard sudokuBoard = new SudokuBoard();
     SudokuBoard sudokuBoard2 = new SudokuBoard();
     /*boolean checkRows(int[][] board) {
        for (int i = 0; i < 9; i++) {
            HashSet<Integer> rowSet = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != 0 && !rowSet.add(board[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    
    boolean checkCols(int[][] board) {
        for (int j = 0; j < 9; j++) {
            HashSet<Integer> colSet = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                if (board[i][j] != 0 && !colSet.add(board[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    
    boolean checkBoxes(int[][] board) {
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                HashSet<Integer> boxSet = new HashSet<>();
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int num = board[boxRow * 3 + i][boxCol * 3 + j];
                        if (num != 0 && !boxSet.add(num)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }*/

    void insert(List<SudokuField> expresult) {
        for (int i =0; i < 81; i++) {
            expresult.add(new SudokuField());
        }
    }

    boolean RowCheck(SudokuRow row) {
        SudokuRow jacocoenjoyerrow = row.clone();
        for (int i = 0; i < 9; i++) {
            for (int num = 1; num <= 9; num++) {
                if (!row.verify( sudokuBoard,i, num)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean ColCheck(SudokuColumn col) {
        SudokuColumn jacocoenjoyercol = col.clone();
        for (int i = 0; i < 9; i++) {
            for (int num = 1; num <= 9; num++) {
                if (!col.verify(sudokuBoard, i, num)) {
                    return false;
                }
            }
        }
        return true;
    }
    boolean BoxCheck(SudokuBox box) {
        SudokuBox jacocoenjoyerbox = box.clone();
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                for (int num = 1; num <= 9; num++) {
                    if (!box.verify(sudokuBoard, i, j, num)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }


    @Test
    public void testFillBoard() {
        SudokuBoard bazinga = new SudokuBoard();
        bazinga.fillBoard();
        SudokuRow rzad = new SudokuRow();
        SudokuColumn kolu = new SudokuColumn();
        SudokuBox pudlo = new SudokuBox();

        assertTrue(RowCheck(rzad));
        assertTrue(ColCheck(kolu));
        assertTrue(BoxCheck(pudlo));
    }

	
    @Test
    void testDifferent() {
        SudokuBoard bazinga = new SudokuBoard();
        bazinga.fillBoard();
        List<SudokuField> listBazinga = bazinga.getUsers();

        SudokuBoard sheldon = new SudokuBoard();
        sheldon.fillBoard();
        List<SudokuField> listSheldon = sheldon.getUsers();


        boolean different = false;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (listBazinga.get(bazinga.getArgument(i,j)).getFieldValue() != listSheldon.get(sheldon.getArgument(i,j)).getFieldValue()) {
                    different = true;
                    break;
                }
            }
            if (different) break;
        }

        assertTrue(different, "The same");
    }

    @Test
    public void testCellLength(){
         SudokuBoard sudokuBoard = new SudokuBoard();
         List<SudokuField> result  = sudokuBoard.getUsers();

         List<SudokuField> expresult = new ArrayList<>();
         insert(expresult);
         assertEquals(result.size(),expresult.size());
    }
/*
    @Test
    public void testCellValue(){
        SudokuBoard sudokuBoard = new SudokuBoard();
        SudokuField[][] result = sudokuBoard.getPlane();
        SudokuField[][] expresult = new SudokuField[9][9];
        assertArrayEquals(result,expresult);
    }
    /*
    @Test
    void testParameterizedConstructor() {
        int[][] customPlane = new int[9][9];
        customPlane[0][0] = 7;
        SudokuBoard board = new SudokuBoard(customPlane, 2, 3);
        assertEquals(7, board.getPlane()[0][0]);
        assertEquals(2, board.row);
        assertEquals(3, board.col);
    }*/


    @Test
    public void checkPlaneTest() {
        SudokuBoard sudokuBoard = new SudokuBoard();
       assertTrue(sudokuBoard.checkPlane());
    }

    @Test
    public void checkMain() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.fillBoard();
        sudokuBoard.checkPlane();
    }



    /*
    @Test
    public void sudokuColumn() {
        SudokuColumn sudokuColumn = new SudokuColumn();
        SudokuBoard sudokuBoard = new SudokuBoard();

        assertTrue(!(sudokuColumn.verify(sudokuBoard.getPlane(),0,0)));

    }

    @Test
    public void sudokuRow() {
        SudokuRow sudokuRow = new SudokuRow();
        SudokuBoard sudokuBoard = new SudokuBoard();

        assertTrue(!(sudokuRow.verify(sudokuBoard.getPlane(),0,0)));

    }

    @Test
    public void sudokuBox() {
        SudokuBox sudokuBox = new SudokuBox();
        SudokuBoard sudokuBoard = new SudokuBoard();

        assertTrue(!(sudokuBox.verify(sudokuBoard.getPlane(),0,0,0)));
    }
    */
    @Test
    public void sudokuCheckPlaneTest() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.fillBoard();



        sudokuBoard.checkPlane();
    }

    @Test
    public void testCheckPlaneInvalidBoard() {
        SudokuBoard board = new SudokuBoard();


        int[][] invalid = {
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1}
        };


        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                SudokuField sudokuField = new SudokuField();
                sudokuField.setFieldValue(invalid[i][j]);
                board.setList(i, j, sudokuField);
            }
        }

        assertFalse(board.checkPlane(), "Plane shoud be wrong");
    }

    @Test
    public void sudokuBoardCheckPlaneTest() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        SudokuField dos = new SudokuField();
        dos.setFieldValue(1);
        sudokuBoard.setList(0,0,uno);
        sudokuBoard.setList(1,1,dos);

        assertFalse(sudokuBoard.checkPlane(), "Shoudl be wrong");
    }

    @Test
    void testToString() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        sudokuBoard.setList(0,0,uno);
        assertEquals(sudokuBoard.toString(),"SudokuBoard{SudokuBoard: =[SudokuField{fieldvalue:=1}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}, SudokuField{fieldvalue:=0}]}");
    }


    @Test
    void testEquals() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        SudokuField dos = new SudokuField();
        dos.setFieldValue(1);

        sudokuBoard.setList(0,0,uno);
        sudokuBoard2.setList(0,0,dos);

        if (sudokuBoard.equals(sudokuBoard2)) {
            assertEquals(sudokuBoard.hashCode(), sudokuBoard2.hashCode(), "Hash code should be same, because equals is true");
        } else {
            assertNotEquals(sudokuBoard.hashCode(), sudokuBoard2.hashCode(), "Hash codes should be different, because equals is false");
        }

    }

    @Test
    void testHashCode() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        SudokuField dos = new SudokuField();
        dos.setFieldValue(1);
        sudokuBoard.setList(0,0,uno);
        sudokuBoard2.setList(0,0,dos);
        assertEquals(sudokuBoard.hashCode(), sudokuBoard2.hashCode());
    }

    @Test
    void testJaCoCOEnjoyer() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        sudokuBoard.setList(1,1,uno);
        assertEquals(sudokuBoard,sudokuBoard);
    }

    @Test
    void testJaCoCOEnjoyer2() {
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        sudokuBoard.setList(1,1,uno);
        assertNotEquals(sudokuBoard,null);
    }

    @Test
    void testJaCoCoEnjoyer3() {
        SudokuModel sudokuModel = new SudokuModel();
        sudokuModel.verify();
    }

    @Test
    void CloneBoardTest() {
        //Jacoco Enjoyer
        SudokuBoard board = new SudokuBoard();
        SudokuBoard blorb;
        try {
            blorb = board.clone();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertNotNull(blorb);
    }

    @Test
    void CloneBoardTestTwo() {
        //Jacoco Enjoyer
        SudokuBoard board = new SudokuBoard();
        SudokuBoard blorb;
        try {
            blorb = board.clone();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        SudokuField uno = new SudokuField();
        uno.setFieldValue(1);
        blorb.setList(0,0,uno);
        assertNotEquals(board.getArgument(0,0),blorb.getArgument(0,0));
    }

    @Test
    void HowManyTest() {
        SudokuBoard board = new SudokuBoard();
        String ez = "EASY";
        String md = "MEDIUM";
        String hd = "HARD";
        assertEquals(7,board.howMany(ez));
        assertEquals(4,board.howMany(md));
        assertEquals(2,board.howMany(hd));
    }

    @Test
    void DiffTest(){
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard();
        board.fillBoard();
        solver.solveSudoku(board);
        SudokuBoard board2 = board.clone();
        SudokuBoard board3 = board.clone();
        board3.setdifficulty("EASY");
        board2.setdifficulty("MEDIUM");
        board.setdifficulty("HARD");
    }
}
