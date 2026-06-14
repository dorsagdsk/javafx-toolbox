package com.company.controller;

import javafx.embed.swing.JFXPanel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import sun.applet.Main;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class StartPageController {

    private Stage StartPage= new Stage();

    public void initFunction(Stage StartPage){
        this.StartPage=StartPage;
    }
   @FXML
    private Button BTNnotepade;

    @FXML
    private Button BTNphonebook;

    @FXML
    private Button  BTNshutdown;

    @FXML
    private Button  BTNhistory;

    @FXML
    private Button  BTNstopwatch;

    @FXML
    private Button  BTNzipunzip;

    @FXML
    private Button  BTNmedia;

    @FXML
    private Button  BTNcalculautor;

    @FXML
    private Button  BTNbaceculautor;



    @FXML
    void Basecalculator(ActionEvent event) throws IOException{
        Stage StratPageS = new Stage();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/Base.fxml"));
        loader.load();
        StratPageS.setScene(new Scene(loader.getRoot()));
        StratPageS.show();
    }


    @FXML
    void notepad(ActionEvent event) throws IOException{
        Stage StratPageS = new Stage();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/NotrPadeView.fxml"));
        loader.load();
        StratPageS.setScene(new Scene(loader.getRoot()));
        StratPageS.show();
    }

    @FXML
    void stopwatch(ActionEvent event) throws IOException {
        Stage StratPageS = new Stage();
        Stage stage=(Stage)BTNnotepade.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/StopWatch.fxml"));
        loader.load();
        StratPageS.setScene(new Scene(loader.getRoot()));
        StratPageS.show();

    }



    @FXML
    void history(ActionEvent event) throws IOException{
        Stage StratPageS = new Stage();
        Stage stage=(Stage)BTNhistory.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/DateConverterView.fxml"));
        loader.load();
        StratPageS.setScene(new Scene(loader.getRoot()));
        StratPageS.show();
    }



    @FXML
    void media(ActionEvent event)throws  IOException {
        Stage StartPageS = new Stage();
        Stage stage=(Stage)BTNmedia.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/MediaPlayerView.fxml"));
        loader.load();
        StartPageS.setScene(new Scene(loader.getRoot()));
        StartPageS.show();
    }



    @FXML
    void phonebook(ActionEvent event)throws IOException {
        Stage StartPageS = new Stage();
        Stage stage=(Stage)BTNphonebook.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/PhoneBookView.fxml"));
        loader.load();
        PhoneBookController controller = loader.getController();
        controller.in();
        StartPageS.setScene(new Scene(loader.getRoot()));
        StartPageS.show();

    }



    @FXML
    void calculator(ActionEvent event)throws IOException  {
        Stage StartPageS = new Stage();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/calculatorView.fxml"));
        loader.load();
        StartPageS.setScene(new Scene(loader.getRoot()));
        StartPageS.show();

    }


    @FXML
    void shutdown(ActionEvent event) throws IOException{
        Stage StartPageS = new Stage();
        Stage stage=(Stage)BTNshutdown.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/ShutDownView.fxml"));
        loader.load();
        StartPageS.setScene(new Scene(loader.getRoot()));
        StartPageS.show();

    }


    @FXML
    void zip(ActionEvent event) throws IOException{
        Stage StartPageS = new Stage();
        Stage stage=(Stage)BTNzipunzip.getScene().getWindow();
        stage.close();
        FXMLLoader loader= new FXMLLoader(this.getClass().getResource("../view/ZipeUnzipeView.fxml"));
        loader.load();
        StartPageS.setScene(new Scene(loader.getRoot()));
        StartPageS.show();
    }

}
