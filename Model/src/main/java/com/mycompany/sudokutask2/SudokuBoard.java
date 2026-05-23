package com.mycompany.sudokutask2;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class SudokuBoard implements Serializable, Cloneable {

    //SudokuField[][] plane;
    //List<SudokuField> planeList = new ArrayList<>();

    //Ważne roziwązanie wzięte z internetu, tworzy listę 81 SudekuField zamiast na NULL daje na 0
    // poprzednie roziwązanie nie działało w przypadku testów

    // ------------------------------------------------
    List<SudokuField> planeList = IntStream.range(0, 81)
            .mapToObj(i -> {
                SudokuField field = new SudokuField();
                field.setFieldValue(0);
                return field;
            })
            .collect(Collectors.toList());
    // ------------------------------------------------


    public List<SudokuField> getUsers() {
        return Collections.unmodifiableList(planeList);
    }

    public int getArgument(int x, int y) {
        int index = x * 9 + y;
        return planeList.get(index).getFieldValue();
    }

    public void setList(int x, int y,SudokuField sudokuField) {
        int index = x * 9 + y;
        planeList.set(index,sudokuField);
    }

    public boolean canPlace(int row, int col, int num) {
        for (int x = 0; x < 9; x++) {
            if (getArgument(row, x) == num || getArgument(x, col) == num) {
                return false;
            }
        }

        int srow = row - (row % 3);
        int scol = col - (col % 3);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (getArgument(srow + i, scol + j) == num) {
                    return false;
                }
            }
        }

        return true;
    }


    private List<Integer> generateShuffledNumbers() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }
        Collections.shuffle(numbers);
        return numbers;
    }

    public void fillBoard() {
        List<Integer> numbers = generateShuffledNumbers();


        for (int i = 0; i < 9; i++) {
            int randrow = numbers.get(8 - i) - 1;
            int randcol = numbers.get(i) - 1;
            int newnum = i + 1;

            if (getArgument(randrow,randcol) == 0 && canPlace(randrow, randcol, newnum)) {
                SudokuField num = new SudokuField();
                num.setFieldValue(newnum);
                setList(randrow,randcol,num);
            }
        }
    }



    Boolean checkPlane() {

        SudokuRow row = new SudokuRow();
        SudokuColumn col = new SudokuColumn();
        SudokuBox box = new SudokuBox();

        for (int i = 0; i < 9; i++) {
            for (int num = 1; num <= 9; num++) {
                if (!row.verify(this,i,num) || !col.verify(this, i, num)) {
                    return false;
                }
            }
        }

        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                for (int num = 1; num <= 9; num++) {
                    if (!box.verify(this, i, j, num)) {
                        return false;
                    }
                }
            }
        }

        return true;

    }



    int howMany(String level) {
        int number = 0;

        if (java.util.Objects.equals(level, "EASY")) {
            number = 7;
        }
        if (java.util.Objects.equals(level, "MEDIUM")) {
            number = 4;
        }
        if (java.util.Objects.equals(level, "HARD")) {
            number = 2;
        }
        return number;
    }



    public void setdifficulty(String level) {
        int toRemove = 81 - (howMany(level) * 9);
        Random random = new Random();
        int removed = 0;

        while (removed < toRemove) {
            int randRow = random.nextInt(9);
            int randCol = random.nextInt(9);

            if (getArgument(randRow, randCol) != 0) {
                SudokuField empty = new SudokuField();
                setList(randRow, randCol, empty);
                removed++;
            }
        }
    }


    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
                .add("SudokuBoard: ", Arrays.deepToString(planeList.toArray())).toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SudokuBoard)) {
            return false;
        }
        SudokuBoard that = (SudokuBoard) o;
        return Objects.equal(planeList, that.planeList);

    }

    @Override
    public int hashCode() {
        return Objects.hashCode(planeList);
    }

    @Override
    public SudokuBoard clone() {
        try {
            SudokuBoard clone = (SudokuBoard) super.clone();
            //copy mutable state here, so the clone can't change the internals of the original
            //clone.planeList = this.planeList.clone();
            clone.planeList = new ArrayList<>();
                for (SudokuField num : planeList) {
                    clone.planeList.add(num.clone());
                }
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
