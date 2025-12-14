module com.my.klinikmanager {
    requires javafx.controls;
    requires javafx.fxml;
    
    requires java.sql;
    requires javafx.base;
    
    opens com.my.klinikmanager to javafx.fxml, javafx.base;
    opens com.my.klinikmanager.model to javafx.base;
    exports com.my.klinikmanager;
}
