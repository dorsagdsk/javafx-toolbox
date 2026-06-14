package com.company.controller;

import com.company.controller.PersonAddController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import com.company.model.Person;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;


import java.io.IOException;

public class PhoneBookController {
    FileC fileClass = new FileC();
    Stage phoneBookStage;

    @FXML
    private TableView<Person> personTable;
    @FXML
    private TableColumn<Person, String> firstNameColumn;
    @FXML
    private TableColumn<Person, String> lastNameColumn;
    @FXML
    private TableColumn<Person, String> Addressculm;
    @FXML
    private TableColumn<Person, String> PhoneNumberculm;
    @FXML
     private  Button BTNback;


    private ObservableList<Person> personData = FXCollections.observableArrayList(fileClass.ReadInF());

    public void in() {
        personTable.setItems(personData);
    }

    public ObservableList<Person> getPersonData() {
        return personData;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    Stage primaryStage ;
    Stage p2 = new Stage();
    @FXML
    private Button btnBACK;


    public PhoneBookController() {
    }

    public boolean showPersonEditDialog(Person person) {
        try {
            // Load the fxml file and create a new stage for the popup dialog.
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(this.getClass().getResource("../view/PersonAddView.fxml"));
            AnchorPane page = (AnchorPane) loader.load();

            // Create the dialog Stage.
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Edit Person");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(primaryStage);
            Scene scene = new Scene(page);
            dialogStage.setScene(scene);

            // Set the person into the controller.
            PersonAddController controller = loader.getController();
            controller.setMessStage(dialogStage);
            controller.setPerson(person);          //go to PersonAddController so set PERSON

            // Show the dialog and wait until the user closes it
            dialogStage.showAndWait();

            return controller.isOkClicked();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

     //Initializes the controller class. This method is automatically called
     // after the fxml file has been loaded.
    @FXML
    private void initialize() {
        // Initialize the person table with the two columns.
        firstNameColumn.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        lastNameColumn.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());
        Addressculm.setCellValueFactory(cellData -> cellData.getValue().ADDRESSProperty());
        PhoneNumberculm.setCellValueFactory(cellData -> cellData.getValue().PHONENUMBERProperty());

        ;

        // Listen for selection changes and show the person details when changed.
        personTable.getSelectionModel().selectedItemProperty();
    }



    @FXML
    private void DeletePerson() {
        int selectedIndex = personTable.getSelectionModel().getSelectedIndex();
        Person selectedPhoneBook = this.personTable.getSelectionModel().getSelectedItem();
        if (selectedIndex >= 0) {
            fileClass.RemoveinF(selectedPhoneBook);
            personTable.getItems().remove(selectedIndex);
        } else {
            // Nothing selected.
            Alert alert = new Alert(AlertType.WARNING);
            alert.initOwner(getPrimaryStage());
            alert.setTitle("No Selection");
            alert.setHeaderText("No Person Selected");
            alert.setContentText("Please select a person in the table.");

            alert.showAndWait();
        }
    }


    @FXML
    private void NewPerson() {
        Person tempPerson = new Person();
        boolean okClicked = showPersonEditDialog(tempPerson);
        if (okClicked) {
            getPersonData().add(tempPerson);
            personTable.setItems(getPersonData());
        }
    }

    @FXML
    private void EditPerson() {
        Person selectedPerson = personTable.getSelectionModel().getSelectedItem();
        if (selectedPerson != null) {
           fileClass.RemoveinF(selectedPerson);
            boolean okClicked = showPersonEditDialog(selectedPerson);
        } else {
            // Nothing selected.
            Alert alert = new Alert(AlertType.WARNING);
            alert.initOwner(getPrimaryStage());
            alert.setTitle("No Selection");
            alert.setHeaderText("No Person Selected");
            alert.setContentText("Please select a person in the table.");

            alert.showAndWait();
        }
    }

    public void pressback(ActionEvent actionEvent) throws IOException {
        Stage stage=(Stage)BTNback.getScene().getWindow();
        stage.close();


        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        p2.setScene(new Scene(loader.getRoot()));
        p2.show();
    }
}
