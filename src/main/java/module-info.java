module formscan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires tess4j;

    opens com.formscan to javafx.fxml;
    opens com.formscan.controller to javafx.fxml;
    opens com.formscan.model to javafx.base; // ✅ Ajout nécessaire

    exports com.formscan;
    exports com.formscan.controller;
}
