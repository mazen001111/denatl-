module com.example.demo1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    opens ui to javafx.fxml;
    exports ui;
}