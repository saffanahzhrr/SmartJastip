module com.mycompany.smartjastip {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.smartjastip to javafx.fxml;
    opens com.mycompany.smartjastip.controller to javafx.fxml;

    exports com.mycompany.smartjastip;
    exports com.mycompany.smartjastip.controller;
    exports com.mycompany.smartjastip.model;
    exports com.mycompany.smartjastip.view;
}
