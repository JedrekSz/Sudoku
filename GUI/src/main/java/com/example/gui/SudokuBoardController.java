package com.example.gui;

import com.mycompany.sudokudao.JdbcSudokuBoardDao;
import com.mycompany.sudokutask2.*;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.MessageFormat;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;



public class SudokuBoardController implements UnaryOperator<TextFormatter.Change> {

    private ResourceBundle bundle;
    @FXML
    private ComboBox<String> languageBox;
    @FXML
    private Button check;
    @FXML
    private Button save;
    @FXML
    private Button load;
    @FXML
    private VBox vbox;
    @FXML
    private Label messageLabel;
    @FXML
    private Label difficultyLabel;
    private final TextField[][] cells = new TextField[9][9];
    private boolean wasLoadedFromFile = false;
    private static final Logger logger = LoggerFactory.getLogger(SudokuBoardController.class);

    SudokuBoard sudokuBoardNew;

    BacktrackingSudokuSolver backtrackingSudokuSolver = new BacktrackingSudokuSolver();
    SudokuBoard sudokuBoard = new SudokuBoard();



    public void updateTexts(ResourceBundle bundle) {
        this.bundle = bundle;

        save.setText(bundle.getString("save"));
        load.setText(bundle.getString("load"));
        check.setText(bundle.getString("check"));
        difficultyLabel.setText(bundle.getString("difficulty"));
    }


    @Override
    public TextFormatter.Change apply(TextFormatter.Change change) {
        String newText = change.getControlNewText();
        if (newText.matches("[1-9]?")) {
            return change;
        } else {
            return null;
        }
    }

    @FXML
    public void initialize() {
        sudokuBoard.fillBoard();
        backtrackingSudokuSolver.solveSudoku(sudokuBoard);
    }


    public void updateGrid(String diff) {
        sudokuBoardNew = sudokuBoard.clone();
        if (!wasLoadedFromFile) {
            sudokuBoardNew.setdifficulty(diff);
        }
        wasLoadedFromFile = false;

        vbox.getChildren().clear();

        for (int row = 0; row < 9; row++) {
            HBox hbox = new HBox();
            if (row % 3 == 0 && row != 0) {
                hbox.setPadding(new Insets(10, 0, 0, 0));
            }

            for (int col = 0; col < 9; col++) {
                TextField tf = new TextField();

                tf.setAlignment(Pos.CENTER);
                tf.setPrefWidth(40);
                tf.setPrefHeight(40);
                tf.setTextFormatter(new TextFormatter<>(this));

                if (col % 3 == 0 && col != 0) {
                    HBox.setMargin(tf, new Insets(0, 0, 0, 10));
                }


                int value = sudokuBoardNew.getArgument(row,col);

                if (value != 0) {
                    tf.setText(String.valueOf(sudokuBoardNew.getArgument(row,col)));
                    tf.setEditable(false);
                } else {
                    tf.setText("");
                    tf.setEditable(true);
                }

                hbox.getChildren().add(tf);
                cells[row][col] = tf;

            }
            vbox.getChildren().add(hbox);
        }
        save.setOnAction(e -> {
            try {
                saveSudokuToDatabase(sudokuBoardNew);
            } catch (Exception ex) {
                throw new SudokuException(bundle.getString("exception.load"), ex);
            }
        });

        load.setOnAction(e -> {
            try {
                loadSudokuFromDatabase();
            } catch (Exception ex) {
                throw new SudokuException(bundle.getString("exception.load"), ex);
            }
        });

        check.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            if (verify()) {
                alert.setContentText(bundle.getString("check.success"));
                alert.showAndWait();
            } else {
                alert.setContentText(bundle.getString("check.failure"));
                alert.showAndWait();
            }
        });
    }


    public void updateGrid(String diff, boolean[][] editableFields) {
      vbox.getChildren().clear();

        for (int row = 0; row < 9; row++) {
            HBox hbox = new HBox();
            if (row % 3 == 0 && row != 0) {
                hbox.setPadding(new Insets(10, 0, 0, 0));
            }

            for (int col = 0; col < 9; col++) {
                TextField tf = new TextField();
                tf.setAlignment(Pos.CENTER);
                tf.setPrefWidth(40);
                tf.setPrefHeight(40);
                tf.setTextFormatter(new TextFormatter<>(this));

                if (col % 3 == 0 && col != 0) {
                    HBox.setMargin(tf, new Insets(0, 0, 0, 10));
                }

                int value = sudokuBoardNew.getArgument(row, col);

                if (value != 0) {
                    tf.setText(String.valueOf(value));
                    tf.setEditable(editableFields[row][col]);
                } else {
                    tf.setText("");
                    tf.setEditable(true);
                }

                hbox.getChildren().add(tf);
                cells[row][col] = tf;
            }
            vbox.getChildren().add(hbox);
        }
    }


    private void saveSudokuToDatabase(SudokuBoard sudokuBoard) throws Exception {
        Optional<String> result;

        TextInputDialog dialog = new TextInputDialog();
        try (JdbcSudokuBoardDao jdbcDao = new JdbcSudokuBoardDao()) {
            do {
                dialog.setHeaderText(bundle.getString("textInputDialogIF"));
                dialog.setContentText(bundle.getString("textInputDialogF"));

                result = dialog.showAndWait();
                if (result.isPresent()) {
                    String name = result.get().trim();
                    List<String> existingNames = jdbcDao.names();

                    if (existingNames.contains(name)) {
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setContentText(bundle.getString("save.fileExists"));
                        alert.showAndWait();
                    } else {
                        boolean[][] editable = new boolean[9][9];
                        for (int row = 0; row < 9; row++) {
                            for (int col = 0; col < 9; col++) {
                                if (cells[row][col].isEditable()) {
                                    String text = cells[row][col].getText();
                                    int value = text.isEmpty() ? 0 : Integer.parseInt(text);
                                    SudokuField field = new SudokuField();
                                    field.setFieldValue(value);
                                    sudokuBoard.setList(row, col, field);
                                    editable[row][col] = true;
                                } else {
                                    editable[row][col] = false;
                                }
                            }
                        }
                        SudokuBoardDecorator decorator = new SudokuBoardDecorator(sudokuBoard, editable);
                        jdbcDao.write(name, decorator);
                        logger.info("Saved board to DB: {}", name);

                        Alert success = new Alert(Alert.AlertType.INFORMATION);
                        success.setContentText(MessageFormat.format(
                                bundle.getString("save.success"), "database", name));
                        success.showAndWait();
                        break;
                    }
                } else {
                    break;
                }
            } while (true);
        }
    }

    private void loadSudokuFromDatabase() throws Exception {
        try (JdbcSudokuBoardDao jdbcDao = new JdbcSudokuBoardDao()) {
            List<String> names = jdbcDao.names();

            if (names.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText(bundle.getString("load.noFiles"));
                alert.showAndWait();
                return;
            }

            ChoiceDialog<String> choiceDialog = new ChoiceDialog<>(names.getFirst(), names);
            choiceDialog.setTitle(bundle.getString("load.promptTitle"));
            choiceDialog.setHeaderText(bundle.getString("load.promptHeader"));
            choiceDialog.setContentText(bundle.getString("load.promptContent"));

            Optional<String> result = choiceDialog.showAndWait();
            result.ifPresent(name -> {
                try {
                    SudokuBoardDecorator decorator = jdbcDao.read(name);
                    this.sudokuBoard = decorator.getSudokuBoard();
                    this.sudokuBoardNew = sudokuBoard.clone();
                    this.wasLoadedFromFile = true;

                    updateGrid(difficultyLabel.getText(), decorator.getEditableFields());
                    Alert success = new Alert(Alert.AlertType.INFORMATION);
                    success.setContentText(MessageFormat.format(bundle.getString("load.success"), name));
                    success.showAndWait();
                } catch (Exception e) {
                    Alert error = new Alert(Alert.AlertType.ERROR);
                    error.setContentText(MessageFormat.format(bundle.getString("load.failure"), e.getMessage()));
                    error.showAndWait();
                }
            });
        }
    }



    public void setDifficulty(String difficulty) {
        switch (difficulty) {
            case "EASY" -> difficultyLabel.setText(bundle.getString("easy"));
            case "MEDIUM" -> difficultyLabel.setText(bundle.getString("medium"));
            case "HARD" -> difficultyLabel.setText(bundle.getString("hard"));
            default -> difficultyLabel.setText(difficulty);
        }

    }

    private boolean verify() {
        boolean verify = true;
        int value;
        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                String text = cells[x][y].getText();
                if (text.isEmpty()) {
                    return false;
                }
                value = Integer.parseInt(text);
                if (sudokuBoard.getArgument(x, y) != value) {
                    return false;
                }
            }
        }
        return verify;
    }

}