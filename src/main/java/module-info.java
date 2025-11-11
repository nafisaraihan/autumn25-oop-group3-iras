module group3.iras {
    requires javafx.controls;
    requires javafx.fxml;


    opens group3.iras to javafx.fxml;
    exports group3.iras;
}