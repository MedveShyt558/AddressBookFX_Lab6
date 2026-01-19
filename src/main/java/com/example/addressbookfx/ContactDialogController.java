package com.example.addressbookfx;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ContactDialogController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField phoneField;

    private Contact result;

    public Contact getResult() {
        return result;
    }

    public void setContact(Contact contact) {
        if (contact != null) {
            nameField.setText(contact.getName());
            phoneField.setText(contact.getPhone());
        }
    }

    @FXML
    private void onSave() {
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        String phone = phoneField.getText() == null ? "" : phoneField.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Помилка");
            alert.setContentText("Заповніть ПІП та телефон.");
            alert.showAndWait();
            return;
        }

        result = new Contact(name, phone);
        close();
    }

    @FXML
    private void onCancel() {
        result = null;
        close();
    }

    private void close() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }
}
