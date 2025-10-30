package com.example.Login.Controllers;

import com.example.Login.Models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;

public class LoginViewController {

    @FXML
    private TextField txtUsername;
    @FXML
    private TextField txtPassword;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnCancel;

    private ArrayList<User> userList = new ArrayList<>();

    @FXML
    public void initialize() {
        userList.add(new User("alejandro2007", "123456"));
        userList.add(new User("Dandro07", "FliaHenaoJ11"));

        btnLogin.setOnAction(e -> login());
        btnCancel.setOnAction(e -> cancel());
    }

    @FXML
    private void login() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        boolean found = false;

        for (User user : userList) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                found = true;
                break;
            }
        }

        if (found) {
            showAlert("Login Succesful", "Welcome " + username);
        } else {
            showAlert("Error", "Username or password incorrect / User not created");
        }
    }

    @FXML
    private void cancel() {
        txtUsername.clear();
        txtPassword.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();

    }

    @FXML
    protected void eventKey(KeyEvent event) {

        Object evt = event.getSource();

        if (evt.equals(txtUsername)) {

            if (event.getCharacter().equals(" ")) {
                event.consume();
            }

        } else if (evt.equals(txtPassword)) {
            if (event.getCharacter().equals(" ")) {
                event.consume();
            }
        }
    }
}
