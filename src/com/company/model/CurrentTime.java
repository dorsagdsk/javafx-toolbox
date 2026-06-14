package com.company.model;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CurrentTime implements Runnable {
    @FXML
    private Label currentTimeLabel;

    public CurrentTime(Label currentTimeLabel) {
        this.currentTimeLabel = currentTimeLabel;
    }

    @Override
    public void run() {
        try {
            while (true) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
                String dateString = simpleDateFormat.format(new Date());
                Platform.runLater(() -> currentTimeLabel.setText(dateString));
                Thread.sleep(1000);
            }
        } catch (Exception e) {
        }
    }
}