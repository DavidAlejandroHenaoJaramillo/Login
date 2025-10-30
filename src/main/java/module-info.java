module com.example.Login {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.Login.App to javafx.fxml;
    exports com.example.Login.App;

    opens com.example.Login.Controllers to javafx.fxml;
    exports com.example.Login.Controllers;

    opens com.example.Login.Models to javafx.fxml;
    exports com.example.Login.Models;
}
