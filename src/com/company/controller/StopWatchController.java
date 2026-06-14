package com.company.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class StopWatchController {
    private final Stage primaryStage=new Stage();
    @FXML
    private Text TXT;

    @FXML
    private Button btnBACK;

    @FXML
    private Button BTNS;

    private int hours;
    private int minutes;
    private int seconds;
    private Timeline timeline;

    public void STnow() {
        KeyFrame key = new KeyFrame(Duration.millis(1000), e -> {
            seconds++;
            setTime();
        });

        timeline = new Timeline(key);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    public void pause() {
        timeline.pause();
    } // pause kardn time



    public void clear() { // pak kardan time
        timeline.stop();
        hours = 0;
        minutes = 0;
        seconds = 0;
        setTime();
    }
    public void setTime() {
        if (seconds == 60) {// flip 60 seconds over to a minute
            seconds = 0;
            minutes++;
        }
        if (minutes == 60) {// flip 60 minutes over to an hour
            minutes = 0;
            hours++;
        }

        // ensure that values < 10 are padded with a 0
        String h = hours >= 10 ? String.valueOf(hours) : "0" + hours;
        String m = minutes >= 10 ? String.valueOf(minutes) : "0" + minutes;
        String s = seconds >= 10 ? String.valueOf(seconds) : "0" + seconds;

        TXT.setText(h + ":" + m + ":" + s);
    }


    @FXML
    void PREESS (ActionEvent event){
          // if we press start or resume the buttom will be pause
        if (BTNS.getText().equals("START") || BTNS.getText().equals("Resume")) {
            STnow();
            BTNS.setText("Pause");
        } else {
            pause();
            BTNS.setText("Resume");
        }
    }


    @FXML
    void PREESR (ActionEvent event){ // if we stop the time the name of btn will be start

        clear();
        BTNS.setText("START");

    }

    @FXML
    void PREESBACK (ActionEvent event) throws IOException {  // back to start page
        Stage stage = (Stage) btnBACK.getScene().getWindow();
        stage.close();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        primaryStage.setScene(new Scene(loader.getRoot()));
        primaryStage.show();

    }
}









