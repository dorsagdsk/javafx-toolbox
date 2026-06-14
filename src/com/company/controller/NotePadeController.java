package com.company.controller;

import com.company.model.NotePadeT;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import sun.applet.Main;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;

public class NotePadeController {


    private NotePadeT notePadText;
    @FXML
    private TextArea textArea;

    @FXML
    void aboutH(ActionEvent event) { //this ActionEvent is for showing a message in about
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setContentText("Hello this is my notepad");
        alert.show();
    }

    @FXML
    void deleteH(ActionEvent event) { // tamam mohtaviyat textArea ra pak mikond
        textArea.clear();
    } //for clean all the info in notepad

    @FXML
    void closeH(ActionEvent event) throws IOException{   // this for back to Start page
        Stage StartPage = new Stage();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        StartPage.setScene(new Scene(loader.getRoot()));
        StartPage.show();
    }

    @FXML
    void newFileH(ActionEvent event) {// textArea ra pak mikonad va az an be onvan text file jadid estefade mikonim
        textArea.clear();
    }

    @FXML
    void saveH(ActionEvent event) { // with choose a file this ActionEvent will save the file

        FileChooser fileChooser = new FileChooser();
        FileChooser.ExtensionFilter filter = new FileChooser.ExtensionFilter("text file","*.txt");
        File saveFile = fileChooser.showOpenDialog(null);
        try {
            FileWriter writer = new FileWriter(saveFile); //this for save the info in the file
            writer.write(textArea.getText());
            writer.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }

    @FXML
    void openH(ActionEvent event) { //for opening an existaing file

        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File("./"));
        File file = fileChooser.showOpenDialog(null);
        if(file != null) {
            try {
                ArrayList<String> lines = (ArrayList<String>) Files.readAllLines(file.toPath()); // read all the line of the file
                notePadText = new NotePadeT(file.toPath(),lines);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
            textArea.clear();
            notePadText.getContent().forEach(line -> textArea.appendText((line + "\n"))); // reading all the line

        }
    }
}

