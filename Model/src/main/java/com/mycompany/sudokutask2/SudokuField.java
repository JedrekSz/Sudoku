package com.mycompany.sudokutask2;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

public class SudokuField implements Serializable, Cloneable, Comparable<SudokuField> {
    private int fieldvalue = 0;

    private PropertyChangeSupport support = new PropertyChangeSupport(this);


    public int getFieldValue() {
        return fieldvalue;
    }


    public void setFieldValue(int value) {
        int previous = this.fieldvalue;
        this.fieldvalue = value;
        support.firePropertyChange("value", previous, value);
    }

    public void addFieldValueListener(PropertyChangeListener listener) {
        this.support.addPropertyChangeListener(listener);
    }

    public void removeFieldValueListener(PropertyChangeListener listener) {
        this.support.removePropertyChangeListener(listener);
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
                .add("fieldvalue:", fieldvalue)
                .toString();
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SudokuField)) {
            return false;
        }
        SudokuField that = (SudokuField) o;
        return Objects.equal(fieldvalue, that.fieldvalue);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(fieldvalue);
    }

    @Override
    public int compareTo(SudokuField o) throws NullPointerException {
        if (o == null) {
            throw new NullPointerException();
        }
        if (this.fieldvalue == o.fieldvalue) {
            return 0;
        } else if (this.fieldvalue < o.fieldvalue) {
            return -1;
        } else {
            return 1;
        }
    }

    @Override
    public SudokuField clone() {
        try {
            SudokuField clone = (SudokuField) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}