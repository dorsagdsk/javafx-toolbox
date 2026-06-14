package com.company.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


import java.io.*;
import java.nio.file.*;
import java.util.zip.*;


public class ZipUnzipCountroller {


    private Stage zipUnzipStage;


    @FXML
    private TextField zipNameFLD;
    @FXML
    private TextField unzipNameFLD;
    @FXML
    private Label errorLBL;
    @FXML
    private Button backBTN;

    @FXML
    void backH(ActionEvent event) throws IOException { // this for back to start page
        Stage StartPage = new Stage();
        Stage stage=(Stage)backBTN.getScene().getWindow();
        stage.close();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        StartPage.setScene(new Scene(loader.getRoot()));
        StartPage.show();
    }

    @FXML
    void unzipH(ActionEvent event) { // make the file unzipe
        try {
            if(!unzipNameFLD.getText().equals("")){ // first we should enter the name file
                FileChooser fileChooser =new FileChooser();
                File file = fileChooser.showOpenDialog(zipUnzipStage);
                Path path = Paths.get(file.getAbsolutePath());
                if(path != null){
                    try {
                        unzip(path.toString(),unzipNameFLD.getText());
                    }catch (IOException e){
                        System.out.println(e.getMessage());
                    }
                }
                errorLBL.setTextFill(Color.DARKBLUE);
                errorLBL.setText("Done");
            }else {
                errorLBL.setText("Enter File Name!");
            }

        }catch (NullPointerException e){}

    }

    void unzip(String zipPath, String fileName)throws IOException{ // path of the file
        File destinationFile = new File(fileName);
        if( ! destinationFile.exists()){
            destinationFile.mkdir();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipPath));
        ZipEntry zipEntry = zipInputStream.getNextEntry();

        while (zipEntry != null){
            String destinationPath = fileName+ File.separator+zipEntry.getName();
            if(! zipEntry.isDirectory()){ // this Extract the file if it is exists
                extractFile(zipInputStream,destinationPath);
            }else {
                File directory= new File(destinationPath);
                directory.mkdirs();
            }
            zipInputStream.closeEntry();
            zipEntry=zipInputStream.getNextEntry();
        }
        zipInputStream.close();
    }

    void extractFile(ZipInputStream zipInputStream , String destinationPath) throws IOException{ // file zip ra extract mikonad
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(destinationPath));
        byte[] bytes = new byte[4096];
        int size=0;
        while ( (size = zipInputStream.read(bytes)) > 0){
            bufferedOutputStream.write(bytes,0,size);
        }
        bufferedOutputStream.close();
    }


    @FXML
    void zipH(ActionEvent event) { // finding the file (file chooser)
        try {
            if (!zipNameFLD.getText().equals("")) {
                FileChooser fileChooser = new FileChooser();
                File file = fileChooser.showOpenDialog(zipUnzipStage);
                Path path = Paths.get(file.getAbsolutePath());
                if (path != null) {
                    try {
                        zipFile(path, zipNameFLD.getText());
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                }
                errorLBL.setTextFill(Color.DARKBLUE);
                errorLBL.setText("Done");
            }else {
                errorLBL.setText("Enter File Name!"); // if we didnt enter the name of file this print erorr
            }

        }catch (NullPointerException e){}

    }

    void zipFile(Path path, String fileName) throws IOException { // zip the file
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(fileName));
             FileInputStream fileInputStream = new FileInputStream(path.toFile())){

            ZipEntry zipEntry = new ZipEntry(path.getFileName().toString());
            zipOutputStream.putNextEntry(zipEntry);

            byte[] bytes = new byte[1024];
            int size;
            while ((size = fileInputStream.read(bytes)) > 0){
                zipOutputStream.write(bytes,0,size);
            }
            zipOutputStream.closeEntry();
        }
    }
}
