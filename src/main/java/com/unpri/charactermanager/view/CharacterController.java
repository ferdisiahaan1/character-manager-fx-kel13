package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML private Label countLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;
    @FXML private Label avgLevelLabel;

    private CharacterManager manager;

    @FXML
    private void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        clearMessage();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        clearMessage();

        String name = nameField.getText().trim();
        String problem = validateName(name);
        if (problem != null) {
            showError(problem, nameField);
            nameField.requestFocus();
            return;
        }

        int level;
        try {
            level = Integer.parseInt(levelSpinner.getEditor().getText().trim());
        } catch (NumberFormatException ex) {
            showError("Level harus berupa angka", levelSpinner);
            levelSpinner.requestFocus();
            return;
        }

        CharacterType role = typeCombo.getValue();

        try {
            boolean added = manager.addCharacter(new Character(name, role, level));
            if (!added) {
                showError("Nama sudah dipakai", nameField);
                nameField.requestFocus();
                return;
            }
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), levelSpinner);
            levelSpinner.requestFocus();
            return;
        }

        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        showSuccess("Tersimpan: " + name);
        nameField.requestFocus();
        refreshList();
    }

    @FXML
    private void handleReset() {
        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        clearMessage();
        nameField.requestFocus();
    }

    private String validateName(String name) {
        if (name.isEmpty())                 return "Nama wajib diisi";
        if (name.length() < 3 || name.length() > 20)
                                            return "Nama harus 3-20 karakter";
        if (!name.matches("[A-Za-z ]+"))    return "Nama hanya huruf dan spasi";
        if (manager.isNameTaken(name))      return "Nama sudah dipakai";
        return null;
    }

    private void refreshList() {
        cardsBox.getChildren().clear();
        var characters = manager.getAllCharacters();
        if (characters.isEmpty()) {
            Label emptyHint = new Label("Belum ada karakter — tambahkan karakter pertama di form");
            emptyHint.setStyle("-fx-text-fill: #475569; -fx-font-style: italic; -fx-font-size: 13px;");
            cardsBox.getChildren().add(emptyHint);
        } else {
            for (Character c : characters) {
                cardsBox.getChildren().add(createCard(c));
            }
        }

        int total = manager.getTotalCharacters();
        double avg = manager.getAverageLevel();
        countLabel.setText(total + " karakter");
        if (avgLevelLabel != null) {
            avgLevelLabel.setText(String.format("Rata-rata level: %.1f", avg));
        }
        statusLabel.setText("Total: " + total + " karakter  |  Siap");
    }

    private Label createCard(Character c) {
        String info = String.format(
                "%s  •  %s  •  Lv.%d  •  HP: %d  •  ATK: %d",
                c.getName(), c.getType(), c.getLevel(), c.getHitPoints(), c.getAttackPower()
        );

        String accent;
        String bg;
        switch (c.getType()) {
            case WARRIOR -> {
                accent = "#DC2626";
                bg = "#FEF2F2";
            }
            case MAGE -> {
                accent = "#7C3AED";
                bg = "#F5F3FF";
            }
            case ARCHER -> {
                accent = "#059669";
                bg = "#ECFDF5";
            }
            default -> {
                accent = "#0284C7";
                bg = "#F0F9FF";
            }
        }

        Label card = new Label(info);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color: " + bg + ";" +
                "-fx-text-fill: #0F172A;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-border-color: " + accent + ";" +
                "-fx-border-width: 0 0 0 4;" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 10 14;"
        );
        return card;
    }

    private void showError(String text, Control source) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #B91C1C; -fx-font-weight: bold;");
        source.setStyle("-fx-border-color: #DC2626; -fx-border-width: 2; -fx-border-radius: 6;");
    }

    private void showSuccess(String text) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #047857; -fx-font-weight: bold;");
    }

    private void clearMessage() {
        messageLabel.setText(" ");
        messageLabel.setStyle("");
        nameField.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #94a3b8; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 7 10;");
        levelSpinner.setStyle("-fx-border-color: #94a3b8; -fx-border-radius: 6;");
    }
}