package com.example.addressbookfx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private TableView<Contact> contactsTable;

    @FXML
    private TableColumn<Contact, String> nameColumn;

    @FXML
    private TableColumn<Contact, String> phoneColumn;

    @FXML
    private TextField searchField;

    private final ObservableList<Contact> contacts = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        contacts.add(new Contact("Іван Петренко", "0991234567"));
        contacts.add(new Contact("Марія Іванова", "0679876543"));
        contacts.add(new Contact("Олег Шевченко", "0501122334"));

        FilteredList<Contact> filteredList = new FilteredList<>(contacts, p -> true);

        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            String filter = newValue == null ? "" : newValue.trim().toLowerCase();
            filteredList.setPredicate(contact -> {
                if (filter.isEmpty()) return true;
                return contact.getName().toLowerCase().contains(filter)
                        || contact.getPhone().toLowerCase().contains(filter);
            });
        });

        SortedList<Contact> sortedList = new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(contactsTable.comparatorProperty());
        contactsTable.setItems(sortedList);
    }

    @FXML
    private void onAdd() {
        Contact created = openContactDialog(null);
        if (created != null) {
            contacts.add(created);
            showInfo("Успіх", "Контакт додано.");
        }
    }

    @FXML
    private void onEdit() {
        Contact selected = contactsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Помилка", "Оберіть контакт для редагування");
            return;
        }

        Contact updated = openContactDialog(selected);
        if (updated != null) {
            selected.setName(updated.getName());
            selected.setPhone(updated.getPhone());
            showInfo("Успіх", "Контакт оновлено.");
        }
    }

    @FXML
    private void onDelete() {
        Contact selected = contactsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Помилка", "Оберіть контакт для видалення");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Підтвердження");
        alert.setHeaderText("Видалення контакту");
        alert.setContentText("Ви впевнені, що хочете видалити контакт?");

        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            contacts.remove(selected);
            showInfo("Успіх", "Контакт видалено.");
        }
    }

    @FXML
    private void onSearch() {
        contactsTable.requestFocus();
    }

    @FXML
    private void onOtherLabs() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("other-labs.fxml"));
            Scene scene = new Scene(loader.load(), 520, 380);

            Stage stage = new Stage();
            stage.setTitle("Other Labs");
            stage.initOwner(contactsTable.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (Exception e) {
            showWarning("Помилка", "Не вдалося відкрити Other Labs: " + e.getMessage());
        }
    }

    @FXML
    private void onOpenSecondWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("contacts-view.fxml"));
            Scene scene = new Scene(loader.load());

            ContactsViewController controller = loader.getController();
            controller.setContacts(contacts);

            Stage stage = new Stage();
            stage.setTitle("Контакти (2 вікно)");
            stage.initOwner(contactsTable.getScene().getWindow());
            stage.initModality(Modality.NONE);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showWarning("Помилка", "Не вдалося відкрити друге вікно: " + e.getMessage());
        }
    }

    private Contact openContactDialog(Contact contactToEdit) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("contact-dialog.fxml"));
            Scene scene = new Scene(loader.load());

            ContactDialogController controller = loader.getController();
            controller.setContact(contactToEdit);

            Stage dialogStage = new Stage();
            dialogStage.setTitle(contactToEdit == null ? "Додати контакт" : "Редагувати контакт");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(contactsTable.getScene().getWindow());
            dialogStage.setScene(scene);
            dialogStage.showAndWait();

            return controller.getResult();
        } catch (IOException e) {
            showWarning("Помилка", "Не вдалося відкрити вікно: " + e.getMessage());
            return null;
        }
    }

    private void showWarning(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(text);
        alert.showAndWait();
    }

    private void showInfo(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(text);
        alert.showAndWait();
    }
}
