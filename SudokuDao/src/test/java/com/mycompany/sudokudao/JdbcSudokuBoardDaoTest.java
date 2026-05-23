package com.mycompany.sudokudao;

import com.mycompany.sudokutask2.SudokuBoard;
import com.mycompany.sudokutask2.SudokuBoardDecorator;
import com.mycompany.sudokutask2.SudokuField;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcSudokuBoardDaoTest {
    JdbcSudokuBoardDao dao;

    private SudokuBoardDecorator createSampleDecorator() {
        SudokuBoard board = new SudokuBoard();
        boolean[][] editableFields = new boolean[9][9];

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                SudokuField field = new SudokuField();
                field.setFieldValue((row * 3 + col) % 9 + 1);
                board.setList(row, col, field);
                editableFields[row][col] = (row + col) % 2 == 0;
            }
        }

        return new SudokuBoardDecorator(board, editableFields);
    }

    @BeforeEach
    void setUp() throws Exception {
        dao = new JdbcSudokuBoardDao();
    }

    @AfterEach
    void tearDown() throws Exception {
        if (dao != null) {
            dao.close();
        }
    }


    @Test
    void testLoadSudokuFromDatabase() throws Exception {
        String boardName = "TestLoadBoard";
        SudokuBoardDecorator decorator = createSampleDecorator();
        dao.write(boardName, decorator);

        SudokuBoardDecorator loadedDecorator = dao.read(boardName);

        SudokuBoard loadedBoard = loadedDecorator.getSudokuBoard();
        boolean[][] editable = loadedDecorator.getEditableFields();

        assertNotNull(loadedBoard);
        assertNotNull(editable);
        assertEquals(decorator.getSudokuBoard().getArgument(0, 0), loadedBoard.getArgument(0, 0));
        assertEquals(decorator.getEditableFields()[0][0], editable[0][0]);
    }

    @Test
    void testNamesDao() throws Exception {
        try (JdbcSudokuBoardDao dao = new JdbcSudokuBoardDao()) {

            String boardName1 = "BoardOne";
            String boardName2 = "BoardTwo";
            SudokuBoardDecorator decorator = createSampleDecorator();

            dao.write(boardName1, decorator);
            dao.write(boardName2, decorator);


            List<String> names = dao.names();


            assertTrue(names.contains(boardName1));
            assertTrue(names.contains(boardName2));
        }
    }

    @Test
    void testGetJdbcDaoReturnsValidDao() throws Exception {
        assertNotNull(dao);


        List<String> names = dao.names();
        assertNotNull(names);
    }



}
