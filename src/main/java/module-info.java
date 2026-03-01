module org.example.laproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.laproject to javafx.fxml;
    exports org.example.laproject;
    exports org.example.laproject.controller;
    opens org.example.laproject.controller to javafx.fxml;
}