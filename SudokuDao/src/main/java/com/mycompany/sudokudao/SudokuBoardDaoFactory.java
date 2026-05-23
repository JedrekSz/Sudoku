package com.mycompany.sudokudao;

import com.mycompany.sudokutask2.SudokuBoardDecorator;

public class SudokuBoardDaoFactory {

    public static Dao<SudokuBoardDecorator> getJdbcDao() throws DaoException {
        try {
            return new JdbcSudokuBoardDao();
        } catch (Exception e) {
            throw new DaoException("Failed to create JDBC DAO", e);
        }
    }
}