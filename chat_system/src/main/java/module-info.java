module com.example.chat_system {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.chat_system to javafx.fxml;
    exports com.example.chat_system;
}