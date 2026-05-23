package com.mycompany.sudokutask2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SudokuFieldTest {
    SudokuField sudokuField = new SudokuField();
    SudokuField sudokuField2 = new SudokuField();

   // @Test
   // void testToString() {

   //     sudokuField.setFieldValue(1);
   //     assertEquals(sudokuField.toString(),"SudokuField{fieldvalue:=1}");
   // }

    @Test
    void testEquals() {
        sudokuField.setFieldValue(2);
        sudokuField2.setFieldValue(2);
        assertEquals(sudokuField, sudokuField2);
    }

    @Test
    void testJaCoCOEnjoyer() {
        sudokuField.setFieldValue(1);
        assertEquals(sudokuField,sudokuField);
    }

    @Test
    void testJaCoCOEnjoyer2() {
        sudokuField.setFieldValue(1);
        assertNotEquals(sudokuField,null);
    }

    @Test
    void testHashCode() {
        SudokuField sudokuField3 = new SudokuField();
        sudokuField.setFieldValue(2);
        sudokuField2.setFieldValue(2);
        sudokuField3.setFieldValue(7);


        assertEquals(sudokuField.hashCode(),sudokuField2.hashCode() );
    }


    @Test
    void CloneFieldTest() {
        //Jacoco Enjoyer
        SudokuField field = new SudokuField();
        SudokuField floob;
        try {
            floob = field.clone();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertNotNull(floob);
    }

    @Test
    void CompareTest() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        SudokuField floob = new SudokuField();
        floob.setFieldValue(2);
        assertEquals(-1, field.compareTo(floob));
        assertEquals(1, floob.compareTo(field));
        assertEquals(0, field.compareTo(field));
        assertThrows(NullPointerException.class, () -> {
            field.compareTo(null);
        });
    }
}
