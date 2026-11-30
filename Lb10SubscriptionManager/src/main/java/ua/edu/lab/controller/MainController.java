package ua.edu.lab.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import ua.edu.lab.dao.RecordDAOImpl;
import ua.edu.lab.model.Record;
import ua.edu.lab.service.RecordService;

import java.time.LocalDate;

public class MainController {

    private final RecordService recordService =
            new RecordService(new RecordDAOImpl());

    private final ObservableList<Record> records =
            FXCollections.observableArrayList();

    private TableView<Record> table;

    private TextField idField;
    private TextField usernameField;
    private TextField typeField;
    private TextField dateField;

    public void start(Stage stage) {

        Label title = new Label("Система обліку підписок");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        table = new TableView<>();
        table.setItems(records);

        TableColumn<Record, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(
                data -> new SimpleIntegerProperty(data.getValue().getId()).asObject()
        );

        TableColumn<Record, String> usernameColumn = new TableColumn<>("Користувач");
        usernameColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getUsername())
        );

        TableColumn<Record, String> typeColumn = new TableColumn<>("Тип підписки");
        typeColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getSubscriptionType())
        );

        TableColumn<Record, String> dateColumn = new TableColumn<>("Дата завершення");
        dateColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getEndDate().toString())
        );

        table.getColumns().addAll(idColumn, usernameColumn, typeColumn, dateColumn);

        idField = new TextField();
        idField.setEditable(false);
        idField.setPromptText("ID");

        usernameField = new TextField();
        usernameField.setPromptText("Ім'я користувача");

        typeField = new TextField();
        typeField.setPromptText("Тип підписки");

        dateField = new TextField();
        dateField.setPromptText("yyyy-MM-dd");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));

        form.add(new Label("ID:"), 0, 0);
        form.add(idField, 1, 0);

        form.add(new Label("Користувач:"), 0, 1);
        form.add(usernameField, 1, 1);

        form.add(new Label("Тип підписки:"), 0, 2);
        form.add(typeField, 1, 2);

        form.add(new Label("Дата завершення:"), 0, 3);
        form.add(dateField, 1, 3);

        Button addButton = new Button("Додати");
        Button updateButton = new Button("Редагувати");
        Button deleteButton = new Button("Видалити");
        Button clearButton = new Button("Очистити");

        addButton.setOnAction(event -> addRecord());
        updateButton.setOnAction(event -> updateRecord());
        deleteButton.setOnAction(event -> deleteRecord());
        clearButton.setOnAction(event -> clearFields());

        table.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        idField.setText(String.valueOf(newValue.getId()));
                        usernameField.setText(newValue.getUsername());
                        typeField.setText(newValue.getSubscriptionType());
                        dateField.setText(newValue.getEndDate().toString());
                    }
                }
        );

        VBox buttons = new VBox(10);
        buttons.getChildren().addAll(
                addButton, updateButton, deleteButton, clearButton
        );

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(title, table, form, buttons);

        Scene scene = new Scene(root, 750, 600);

        stage.setTitle("Лабораторна робота №10 — Варіант 25");
        stage.setScene(scene);
        stage.show();

        refreshTable();
    }

    private void addRecord() {
        try {
            LocalDate date = LocalDate.parse(dateField.getText().trim());

            recordService.addRecord(
                    usernameField.getText(),
                    typeField.getText(),
                    date
            );

            refreshTable();
            clearFields();

            showMessage("Запис успішно додано.");

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void updateRecord() {
        try {
            if (idField.getText().isEmpty()) {
                showError("Виберіть запис у таблиці.");
                return;
            }

            int id = Integer.parseInt(idField.getText());
            LocalDate date = LocalDate.parse(dateField.getText().trim());

            boolean result = recordService.updateRecord(
                    id,
                    usernameField.getText(),
                    typeField.getText(),
                    date
            );

            if (result) {
                refreshTable();
                clearFields();
                showMessage("Запис успішно змінено.");
            } else {
                showError("Запис не знайдено.");
            }

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void deleteRecord() {
        try {
            if (idField.getText().isEmpty()) {
                showError("Виберіть запис у таблиці.");
                return;
            }

            int id = Integer.parseInt(idField.getText());

            boolean result = recordService.deleteRecord(id);

            if (result) {
                refreshTable();
                clearFields();
                showMessage("Запис успішно видалено.");
            } else {
                showError("Запис не знайдено.");
            }

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void refreshTable() {
        records.setAll(recordService.getAllRecords());
    }

    private void clearFields() {
        idField.clear();
        usernameField.clear();
        typeField.clear();
        dateField.clear();
        table.getSelectionModel().clearSelection();
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Повідомлення");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Помилка");
        alert.setHeaderText(null);
        alert.setContentText(message == null ? "Невідома помилка." : message);
        alert.showAndWait();
    }
}