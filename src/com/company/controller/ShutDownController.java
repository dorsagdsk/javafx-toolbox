package com.company.controller;


import com.company.model.CurrentTime;
import com.company.model.RemainingTime;
import com.company.model.SystemOperation;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class ShutDownController implements Initializable {

    RemainingTime remainingTime;
    @FXML
    private Label currentTimeLabel;
    @FXML
    private Slider timeSlider;
    @FXML
    private Label remainingTimeLabel;
    @FXML
    private Button btnback;
    private long sliderValue;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Runnable currentTime = new CurrentTime(currentTimeLabel);
        Thread currentTimeThread = new Thread(currentTime);
        currentTimeThread.start();
        sliderValueSetter();
        remainingTime = new RemainingTime(remainingTimeLabel);
    }

    public void sliderValueSetter() {
        sliderValue = (long) timeSlider.getValue();
        remainingTimeLabel.setText(String.valueOf(sliderValue + "hours"));
    }

    public void setOperation() {  // seting timer for power

        remainingTimeLabel.setStyle("-fx-font-family: System;\n" +
                "    -fx-font-size: 45px;\n" +
                "    -fx-text-fill: #62D000;\n" +
                "    -fx-font-weight: bold;");

        remainingTime.setTimer(sliderValue); // the definde time set by slider
        Runnable remainingTimeRunnable = remainingTime;
        Thread remainingTimeThread = new Thread(remainingTimeRunnable);
        remainingTimeThread.start();
        SystemOperation systemOperation = new SystemOperation();
        systemOperation.setShutdown(sliderValue);

        timeSlider.setDisable(true);
    }

    public void cancelShutdown() {   // in this function can cancle the shutdown

        timeSlider.setDisable(false);
        SystemOperation systemOperation = new SystemOperation();
        systemOperation.cancelOperation();
        remainingTimeLabel.setText("Timer turned off.");
        remainingTime.resetTimer();
        remainingTimeLabel.setStyle("-fx-font-family: System;\n" +
                "    -fx-font-size: 45px;\n" +
                "    -fx-text-fill: #fff;\n" +
                "    -fx-font-weight: bold;");
    }


    public void handleCloseButtonAction(ActionEvent event) {
        Platform.exit();
        System.exit(0);
        ((Stage) (((Button) event.getSource()).getScene().getWindow())).close();

    }


    public void handleMinimizeButton(ActionEvent event) {
        ((Stage) (((Button) event.getSource()).getScene().getWindow())).setIconified(true);
    }

    public void back(ActionEvent event) throws IOException {
        Stage StartPage = new Stage();
        Stage stage=(Stage)btnback.getScene().getWindow();
        stage.close();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        StartPage.setScene(new Scene(loader.getRoot()));
        StartPage.show();
    }
}