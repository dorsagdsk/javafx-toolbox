package com.company.model;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.concurrent.TimeUnit;


public class RemainingTime implements Runnable {
    boolean isTimerActive = true;

    private long currentTime;

    private long shutdownTime;
    @FXML
    private Label remainingTimeLabel;

    public RemainingTime(Label remainingTimeLabel) {
        this.remainingTimeLabel = remainingTimeLabel;
    }


    public void setTimer(long value) {
        currentTime = System.currentTimeMillis();
        shutdownTime = currentTime + (value * 3600 * 1000);
        isTimerActive = true;
    }


    public void resetTimer() {
        remainingTimeLabel.setText("Timer turned off.");
        isTimerActive = false;
    }


    private long calculateRemainingTime() {
        currentTime = System.currentTimeMillis();
        return shutdownTime - currentTime;

    }


    private String formatTime(long millis) {
        String hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(millis),
                TimeUnit.MILLISECONDS.toMinutes(millis) % TimeUnit.HOURS.toMinutes(1),
                TimeUnit.MILLISECONDS.toSeconds(millis) % TimeUnit.MINUTES.toSeconds(1));
        return hms;
    }


    @Override
    public void run() {
        try {
            while (true) {
                Platform.runLater(() -> remainingTimeLabel.setText(formatTime(calculateRemainingTime())));
                Thread.sleep(1000);
                if (isTimerActive == false)
                    break;
            }
        } catch (Exception e) {
        }
    }
}
