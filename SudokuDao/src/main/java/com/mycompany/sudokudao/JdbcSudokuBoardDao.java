package com.mycompany.sudokudao;

import com.mycompany.sudokutask2.SudokuBoard;
import com.mycompany.sudokutask2.SudokuBoardDecorator;
import com.mycompany.sudokutask2.SudokuField;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcSudokuBoardDao implements Dao<SudokuBoardDecorator>, AutoCloseable {
    private final Connection connection;

    public JdbcSudokuBoardDao() throws SQLException {
        this.connection = DriverManager.getConnection("jdbc:h2:./Sudokuboard;AUTO_SERVER=TRUE");
        createTables();
    }

    private void createTables() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS boards (
                    id IDENTITY PRIMARY KEY,
                    name VARCHAR(255) UNIQUE NOT NULL
                );
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS fields (
                    id IDENTITY PRIMARY KEY,
                    board_id BIGINT,
                    row_index INT,
                    col_index INT,
                    cell_value INT,
                    FOREIGN KEY (board_id) REFERENCES boards(id) ON DELETE CASCADE
                );
            """);

            stmt.executeUpdate("""
            CREATE TABLE IF NOT EXISTS editable_fields (
            id IDENTITY PRIMARY KEY,
            board_id BIGINT,
            row_index INT,
            col_index INT,
            editable BOOLEAN,
            FOREIGN KEY (board_id) REFERENCES boards(id) ON DELETE CASCADE
                );
            """);
        }
    }

    @Override
    public SudokuBoardDecorator read(String name) throws DaoException {
        try {
            long boardId = getBoardId(name);
            if (boardId == -1) {
                throw new DaoException("Board not found: " + name);
            }

            SudokuBoard board = new SudokuBoard();
            boolean[][] editableFields = new boolean[9][9];


            String sqlField = "SELECT row_index, col_index, cell_value FROM fields WHERE board_id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sqlField)) {
                stmt.setLong(1, boardId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        int row = rs.getInt("row_index");
                        int col = rs.getInt("col_index");
                        int val = rs.getInt("cell_value");

                        SudokuField field = new SudokuField();
                        field.setFieldValue(val);
                        board.setList(row, col, field);
                    }
                }
            }

            String sqlEdit = "SELECT row_index, col_index, editable FROM editable_fields WHERE board_id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sqlEdit)) {
                stmt.setLong(1, boardId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        int row = rs.getInt("row_index");
                        int col = rs.getInt("col_index");
                        boolean editable = rs.getBoolean("editable");

                        editableFields[row][col] = editable;
                    }
                }
            }

            return new SudokuBoardDecorator(board, editableFields);
        } catch (SQLException e) {
            throw new DaoException("Error reading board", e);
        }
    }


    @Override
    public void write(String name, SudokuBoardDecorator object) throws DaoException {
        try {
            connection.setAutoCommit(false);
            deleteBoardIfExists(name);
            long boardId = insertBoard(name);

            String sqlField = "INSERT INTO fields (board_id, row_index, col_index, cell_value) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(sqlField)) {
                for (int row = 0; row < 9; row++) {
                    for (int col = 0; col < 9; col++) {
                        stmt.setLong(1, boardId);
                        stmt.setInt(2, row);
                        stmt.setInt(3, col);
                        stmt.setInt(4, object.getSudokuBoard().getArgument(row, col));
                        stmt.addBatch();
                    }
                }
                stmt.executeBatch();
            }


            String sqlEdit =
                    "INSERT INTO editable_fields (board_id, row_index, col_index, editable) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(sqlEdit)) {
                for (int row = 0; row < 9; row++) {
                    for (int col = 0; col < 9; col++) {
                        stmt.setLong(1, boardId);
                        stmt.setInt(2, row);
                        stmt.setInt(3, col);
                        stmt.setBoolean(4, object.getEditableFields()[row][col]);
                        stmt.addBatch();
                    }
                }
                stmt.executeBatch();
            }

            connection.commit();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new DaoException("Rollback failed", ex);
            }
            throw new DaoException("Error writing board", e);
        }
    }

    private void deleteBoardIfExists(String name) throws SQLException {
        String sql = "DELETE FROM boards WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        }
    }

    private long insertBoard(String name) throws SQLException {
        String sql = "INSERT INTO boards (name) VALUES (?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        throw new SQLException("Failed to insert board");
    }

    private long getBoardId(String name) throws SQLException {
        String sql = "SELECT id FROM boards WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }
        }
        return -1;
    }

    @Override
    public List<String> names() {
        List<String> result = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM boards")) {
            while (rs.next()) {
                result.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving board names", e);
        }
        return result;
    }

    @Override
    public void close() throws Exception {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}