package com.company;

import com.company.controller.StartPageController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Mainasid extends Application{

    @Override
    public  void start(Stage primaryStage){
       FXMLLoader loader = new FXMLLoader(this.getClass().getResource("\\view\\StartPage.fxml"));
        try{
            loader.load();
        }
        catch (IOException e){

            e.printStackTrace();
        }


        primaryStage.setScene(new Scene(loader.getRoot()));
        primaryStage.setTitle("ToolBox");
        primaryStage.show();
        primaryStage.setResizable(false);

    }
    public static void main(String[] args) {launch(args);}
}
