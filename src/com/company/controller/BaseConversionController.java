package com.company.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import sun.applet.Main;

import java.io.IOException;

public class BaseConversionController {



        private Stage changeBaseStage=new Stage();
        @FXML
        private TextField firstNumberFLD;
        @FXML
        private TextField firstBaseFLD;
        @FXML
        private TextField secondBaseFLD;
        @FXML
        private Label secondNumberLBL;
        @FXML
        private Button  backBTN;


        public void initFunction(Stage changeBaseStage){
            this.changeBaseStage=changeBaseStage;
        }

        @FXML
        void back(ActionEvent event) throws IOException {
            Stage primaryStage = new Stage();
            Stage stage = (Stage) backBTN.getScene().getWindow();
            stage.close();
            FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
            loader.load();
            primaryStage.setScene(new Scene(loader.getRoot()));
            primaryStage.show();

        }

        @FXML
        void changeHandler(ActionEvent event) {
            String secondNumber;
            if((firstNumberFLD.getText() != null) && (firstBaseFLD.getText() != null) && (secondBaseFLD.getText() != null)) {
                try {  // enter three number check if its not null then go to the convert function
                    String firstNumber = firstNumberFLD.getText();
                    int firstBase = Integer.parseInt(firstBaseFLD.getText());
                    int secondBase = Integer.parseInt(secondBaseFLD.getText());

                    secondNumber = convertBase(String.valueOf(firstNumber), firstBase, secondBase);
                } catch (NumberFormatException e) {
                    secondNumber = " ";
                }
                secondNumberLBL.setText(secondNumber.toUpperCase());

            }

        }
        String convertBase(String firstNum , int firstBase , int secondBase){
            return Integer.toString(Integer.parseInt(firstNum,firstBase),secondBase);
        }

    }


