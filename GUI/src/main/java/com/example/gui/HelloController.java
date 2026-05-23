package com.example.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    enum Level {
        EASY, MEDIUM, HARD;
    }

    @FXML
    private ChoiceBox<String> languageChoice;
    private ResourceBundle bundle;
    private Locale selectedLocale = new Locale("en");

    @FXML
    private Label labelDifficulty;

    @FXML
    private ChoiceBox<String> sudokuChoiceLevel;

    public String enumToString(Level level) {
        return level.toString();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        sudokuChoiceLevel.getItems().addAll(
                enumToString(Level.EASY), enumToString(Level.MEDIUM), enumToString(Level.HARD));
        this.bundle = ResourceBundle.getBundle("bundles.MessagesBundle", selectedLocale);
        languageChoice.getItems().addAll("English", "Polski");
        languageChoice.setValue("English");
        languageChoice.setOnAction(e -> {
            String lang = languageChoice.getValue();
            selectedLocale = lang.equals("Polski") ? new Locale("pl") : new Locale("en");
            bundle = ResourceBundle.getBundle("bundles.MessagesBundle", selectedLocale);
            updateTexts();
        });

        updateTexts();
        sudokuChoiceLevel.setOnAction(this::setDifficulty);
    }

    private String getInternalDifficultyKey(String localizedValue) {
        if (localizedValue.equals(bundle.getString("easy"))) {
            return "EASY";
        }
        if (localizedValue.equals(bundle.getString("medium"))) {
            return "MEDIUM";
        }
        if (localizedValue.equals(bundle.getString("hard"))) {
            return "HARD";
        }
        return "EASY";
    }

    private void updateTexts() {
        labelDifficulty.setText(bundle.getString("label.difficulty"));
        sudokuChoiceLevel.getItems().clear();
        sudokuChoiceLevel.getItems().addAll(
                bundle.getString("easy"),
                bundle.getString("medium"),
                bundle.getString("hard")
        );
    }

    public void setDifficulty(ActionEvent e) {
       String difficulty = sudokuChoiceLevel.getValue();
       labelDifficulty.setText(difficulty);
    }

    @FXML
    public void switchToSudokuBoard(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("SudokuBoard.fxml"));
        loader.setResources(bundle);
        Scene scene = new Scene(loader.load(), 470, 460);

        SudokuBoardController controller = loader.getController();

        String localizedValue = sudokuChoiceLevel.getValue();
        String internalKey = getInternalDifficultyKey(localizedValue);
        controller.updateTexts(bundle);
        controller.setDifficulty(internalKey);
        controller.updateGrid(internalKey);


        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setTitle(bundle.getString("title"));
        stage.setScene(scene);
        stage.show();
    }

}