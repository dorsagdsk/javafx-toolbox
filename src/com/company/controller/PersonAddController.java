package com.company.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import  com.company.model.Person;
import java.util.*;

public class PersonAddController {


    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField Address;
    @FXML
    private TextField phonenumber;
    Regex regex=new Regex();
    private Stage MessegStage;
    private Person person;
    private boolean okClicked = false;
    FileC fileClass=new FileC();


     // Initializes the controller class. This method is automatically called
     // after the fxml file has been loaded.

    @FXML
    private void initialize() {
    }


     //Sets the stage of this dialog.

    public void setMessStage(Stage dialogStage) {
        this.MessegStage = dialogStage;
    }


    public void setPerson(Person person) {
        this.person = person;

        firstNameField.setText(person.getFirstName());
        lastNameField.setText(person.getLastName());
        Address.setText(person.getADDRESS());
        phonenumber.setText(person.getPHONENUMBER());

    }


    public boolean isOkClicked() {
        return okClicked;
    }


    @FXML
    private void AddH() {
        if (isInputValid()) {// check if is same with regex
            person.setFirstName(firstNameField.getText());
            person.setLastName(lastNameField.getText());
            person.setADDRESS(Address.getText());
            person.setPHONENUMBER(phonenumber.getText());
            okClicked = true;

            fileClass.WriteInF(person);
            MessegStage.close();
        }
    }


    @FXML
    private void BackH() {
        MessegStage.close();
    }

    private boolean isInputValid() {
        String errorMessage = "";

        if (firstNameField.getText() == null || firstNameField.getText().length() == 0 || regex.nameRegex(firstNameField.getText())==false ) {
            errorMessage += "No valid first name!\n";
        }
        if (lastNameField.getText() == null || lastNameField.getText().length() == 0 || regex.nameRegex(lastNameField.getText())==false) {
            errorMessage += "No valid last name!\n";
        }
        if (phonenumber.getText() == null || phonenumber.getText().length() == 0 || regex.phoneNumberRegex(phonenumber.getText())==false) {
            errorMessage += "No valid phone number!\n";
        }
        if (Address.getText() == null || Address.getText().length() == 0) {
            errorMessage += "No valid Address!\n";
        }
        if (errorMessage.length() == 0) {
            return true;
        } else {
            // Show the error message.
            Alert alert = new Alert(AlertType.ERROR);
            alert.initOwner(MessegStage);
            alert.setTitle("Invalid Fields");
            alert.setHeaderText("Please correct invalid fields");
            alert.setContentText(errorMessage);

            alert.showAndWait();

            return false;
        }
    }

}