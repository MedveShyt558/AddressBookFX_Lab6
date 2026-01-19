package com.example.addressbookfx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class OtherLabsController {

    @FXML
    private Label infoLabel;

    @FXML
    private ImageView imageView;

    @FXML
    private Button changeBtn;

    private Image secondImage;

    @FXML
    public void initialize() {
        secondImage = new Image(
                getClass().getResource("/com/example/addressbookfx/imag2.jpg").toExternalForm()
        );

    }

    @FXML
    private void onChangeImage() {
        imageView.setImage(secondImage);
        infoLabel.setText("Зображення успішно змінено!");
        changeBtn.setDisable(true);
    }
}
