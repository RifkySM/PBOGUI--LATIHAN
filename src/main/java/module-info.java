module com.example.pbogui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.pbogui to javafx.fxml;
    exports com.example.pbogui;
}