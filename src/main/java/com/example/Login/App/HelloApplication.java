package com.example.Login.App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/Login/View/LoginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 684, 656);
        stage.setTitle("Login Bank");
        stage.setScene(scene);
        stage.show();
    }
}
