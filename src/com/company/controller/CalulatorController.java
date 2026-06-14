package com.company.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;


public class CalulatorController{
    @FXML
    private Label result;
    private Stage primaryStage = new Stage();

    private float number1 = 0;

    private float number2 = 0;

    private String operator = "";

    private boolean start = true;

    @FXML
    private Button btnback;


    @FXML
    public void processNumber(ActionEvent event) { // this for enter number
        if (start) {
            result.setText(""); //after every number that we enter the result label will be clean
            start = false;
        }
        String value = ((Button) event.getSource()).getText();
        result.setText(result.getText() + value);
    }

    @FXML
    public void processBinaryOperator(ActionEvent event) {  // this function is for the operator that need two number
        String value = ((Button) event.getSource()).getText();
        if (!value.equals("=")) {
            if (!operator.isEmpty())
                return;

            operator = value;
            number1 = Float.parseFloat(result.getText());
            result.setText("");
        } else {
            if (operator.isEmpty())
                return;

            number2 = Float.parseFloat(result.getText());
            float output = calculateBinaryNumber(number1, number2, operator);
            result.setText(String.valueOf(output));
            operator = "";
        }
    }

    public void processUnaryOperator(ActionEvent event) {  //this function is for the operator that need just one nuber

        String value = ((Button) event.getSource()).getText();
        if (!operator.isEmpty())
            return;

        operator = value;
        number1 = Float.parseFloat(result.getText());
        result.setText("");

        float output = calculateUnaryNumber(number1, operator);
        result.setText(String.valueOf(output));
        operator = "";
    }

    public void ClearFunction(ActionEvent event) {
        operator = "";
        start = true;
        result.setText("");
    }

    public float calculateUnaryNumber(float number1, String operator) { //here we do the calculat process of Unary nummber
        switch (operator) {
            case "√":
                return (long) Math.sqrt(number1);
            case "Sin":
                return (float) Math.sin(number1);
            case "Cos":
                return (long) Math.cos(number1);
            case "Tan":
                return (float) Math.tan(number1);
            case "e^x":
                return (float) Math.exp(number1);
            case "x^2":
                return number1 * number1;
            case "x^3":
                return number1 * number1 * number1;
            case "Log":
                return (float) Math.log10(number1);
            case "ln":
                return (float) Math.log(number1);
            case "x!":
                int fact = 1;
                for (int i = 1; i <= number1; i++)
                    fact = fact * i;
                return fact;
            default:
                break;
        }
        return 0;
    }

    public float calculateBinaryNumber(float number1, float number2, String operator) {
        switch (operator) {         //here we do the calculat process of binary nummber
            case "+":
                return number1 + number2;
            case "-":
                return number1 - number2;
            case "*":
                return number1 * number2;
            case "/":
                if (number2 == 0)
                    return 0;
                return number1 / number2;
            case "Mod":
                return number1 % number2;
            case "x^y":
                return (float) Math.pow(number1, number2);
            default:
                break;
        }
        return 0;
    }

    @FXML
    void preesback(ActionEvent event) throws IOException {
        Stage StartPage = new Stage();
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("../view/StartPage.fxml"));
        loader.load();
        StartPage.setScene(new Scene(loader.getRoot()));
        StartPage.show();
    }
}
