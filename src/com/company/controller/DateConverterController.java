package com.company.controller;

import javafx.event.ActionEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import com.company.model.*;
public class DateConverterController{
    private Stage primaryStage=new Stage();
    Date date;
    @FXML
    private TextField dayFLD;

    @FXML
    private TextField monthFLD;

    @FXML
    private Label persianLBL;

    @FXML
    private TextField yearFLD;
    @FXML
    private Button backBTN;
    @FXML
    void backHandler(ActionEvent event) throws IOException { // this for go to start page
        Stage stage = (Stage) backBTN.getScene().getWindow();
        stage.close();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        primaryStage.setScene(new Scene(loader.getRoot()));
        primaryStage.show();
    }

    @FXML
    void convertHandler(ActionEvent event) {  //in this function we call one function in model thar do the work
        Regex regex=new Regex(); // first cheakif it is null or not then  with  regex
        if(yearFLD.getText() != null && monthFLD.getText() != null && dayFLD.getText() != null){
            if( regex.numberRegex(yearFLD.getText()) && regex.numberRegex(monthFLD.getText()) &&
                    regex.numberRegex(dayFLD.getText())){

                date =new Date(Integer.parseInt(yearFLD.getText()), Integer.parseInt(monthFLD.getText()),
                        Integer.parseInt(dayFLD.getText())); //
                addPersianDateToLBL(); // namaysh tarikh shamsi
            }

        }
    }

// namaysh tarikh bad az set kardan info
    void addPersianDateToLBL(){
        persianLBL.setText(String.valueOf(date.valueOf(date.getTimeStamp())));
    }
}
