module com.example.contaluz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.contaluz to javafx.fxml;
    exports com.example.contaluz;
}