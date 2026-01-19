module com.example.addressbookfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.addressbookfx to javafx.fxml;
    exports com.example.addressbookfx;
}