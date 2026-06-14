package com.company.controller;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.FileChooser;



import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MediaPlayerController implements Initializable {

        private String path;
        private MediaPlayer mediaPlayer;

        @FXML
        private MediaView mediaView;

        @FXML
        private Button openFile;

        @FXML
        private Slider volumeSlider;

        @FXML
        private Slider progressBar;

        @FXML
        private Label label;

        @FXML
        private StackPane pane;

        @FXML
        private Button backBTN;

        @FXML
        private void OpenFileMethod(ActionEvent event) { // open file
            FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(null);
            path = file.toURI().toString();

            if(path != null){
                Media media = new Media(path);
                mediaPlayer = new MediaPlayer(media);
                mediaView.setMediaPlayer(mediaPlayer);

                //creating bindings
                DoubleProperty widthProp = mediaView.fitWidthProperty();
                DoubleProperty heightProp = mediaView.fitHeightProperty();

                widthProp.bind(Bindings.selectDouble(mediaView.sceneProperty(), "width"));
                heightProp.bind(Bindings.selectDouble(mediaView.sceneProperty(), "height"));

                volumeSlider.setValue(mediaPlayer.getVolume()*100);
                volumeSlider.valueProperty().addListener(new InvalidationListener() {
                    @Override
                    public void invalidated(Observable observable) {
                        mediaPlayer.setVolume(volumeSlider.getValue()/100);
                    }
                });

                mediaPlayer.currentTimeProperty().addListener(new ChangeListener<javafx.util.Duration>() {
                    @Override
                    public void changed(ObservableValue<? extends javafx.util.Duration> observable, javafx.util.Duration oldValue, javafx.util.Duration newValue) {
                        progressBar.setValue(newValue.toSeconds());
                    }
                }
                );

                progressBar.setOnMousePressed(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent event) {
                        mediaPlayer.seek(javafx.util.Duration.seconds(progressBar.getValue()));
                    }
                });

                progressBar.setOnMouseDragged(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent event) {
                        mediaPlayer.seek(javafx.util.Duration.seconds(progressBar.getValue()));
                    }
                });

                mediaPlayer.setOnReady(new Runnable() {
                    @Override
                    public void run() {
                        javafx.util.Duration total = media.getDuration();
                        progressBar.setMax(total.toSeconds());
                    }
                });

                mediaPlayer.play();
            }
        }

        @Override
        public void initialize(URL url, ResourceBundle rb) {
            // TODO
        }

        public void pauseVideo(ActionEvent event){
            mediaPlayer.pause();
        }  // pause the video

        public void stopVideo(ActionEvent event){
            mediaPlayer.stop();
        } //  stop the video

        public void playVideo(ActionEvent event){ // play video
            mediaPlayer.play();
            mediaPlayer.setRate(1);
        }

        public void skip5(ActionEvent event){ // 5 second jelo
            mediaPlayer.seek(mediaPlayer.getCurrentTime().add(javafx.util.Duration.seconds(5)));
        }

        public void furtherSpeedUpVideo(ActionEvent event){
            mediaPlayer.setRate(2);
        }

        public void back5(ActionEvent event){ // 5 second back
            mediaPlayer.seek(mediaPlayer.getCurrentTime().add(javafx.util.Duration.seconds(-5)));
        }

        public void furtherSlowDownVideo(ActionEvent event){
            mediaPlayer.setRate(0.5);

        }

   @FXML
    void pressback (ActionEvent event) throws IOException {  // back to menu
            Stage primaryStage = new Stage();
        Stage stage = (Stage) backBTN.getScene().getWindow();
        stage.close();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        primaryStage.setScene(new Scene(loader.getRoot()));
        primaryStage.show();

    }

}

