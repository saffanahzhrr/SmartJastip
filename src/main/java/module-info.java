module com.mycompany.smartjastip {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.smartjastip to javafx.fxml;
    exports com.mycompany.smartjastip;
}
