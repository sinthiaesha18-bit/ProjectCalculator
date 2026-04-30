package com.calculator;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorApp extends Application {

    double firstNumber = 0;
    String operator = "";

    @Override
    public void start(Stage stage) {

        TextField display = new TextField();
        display.setEditable(false);
        display.setEditable(false);
        display.setPrefHeight(60);          
        display.setStyle("-fx-font-size: 24px;");  
        display.setMaxWidth(Double.MAX_VALUE);    

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        
        Button btn0 = new Button("0");
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");

        Button btnDot = new Button(".");
        Button btnAdd = new Button("+");
        Button btnSub = new Button("-");
        Button btnDiv = new Button("/");
        Button btnMod = new Button("%");
        Button btnEqual = new Button("=");
        Button btnCancel = new Button("C");

      
        btn0.setPrefSize(80, 60);
        btn1.setPrefSize(80, 60);
        btn2.setPrefSize(80, 60);
        btn3.setPrefSize(80, 60);
        btn4.setPrefSize(80, 60);
        btn5.setPrefSize(80, 60);
        btn6.setPrefSize(80, 60);
        btn7.setPrefSize(80, 60);
        btn8.setPrefSize(80, 60);
        btn9.setPrefSize(80, 60);

        btnDot.setPrefSize(80, 60);
        btnAdd.setPrefSize(80, 60);
        btnSub.setPrefSize(80, 60);
        btnDiv.setPrefSize(80, 60);
        btnMod.setPrefSize(80, 60);
        btnEqual.setPrefSize(80, 60);
        btnCancel.setPrefSize(80, 60);

        
        btn0.setOnAction(e -> display.appendText("0"));
        btn1.setOnAction(e -> display.appendText("1"));
        btn2.setOnAction(e -> display.appendText("2"));
        btn3.setOnAction(e -> display.appendText("3"));
        btn4.setOnAction(e -> display.appendText("4"));
        btn5.setOnAction(e -> display.appendText("5"));
        btn6.setOnAction(e -> display.appendText("6"));
        btn7.setOnAction(e -> display.appendText("7"));
        btn8.setOnAction(e -> display.appendText("8"));
        btn9.setOnAction(e -> display.appendText("9"));

        btnDot.setOnAction(e -> {
            if (!display.getText().contains(".")) {
                display.appendText(".");
            }
        });

       
        btnCancel.setOnAction(e -> {
            display.clear();
            firstNumber = 0;
            operator = "";
        });

        
        btnAdd.setOnAction(e -> setOperator(display, "+"));
        btnSub.setOnAction(e -> setOperator(display, "-"));
        btnDiv.setOnAction(e -> setOperator(display, "/"));
        btnMod.setOnAction(e -> setOperator(display, "%"));

        
        btnEqual.setOnAction(e -> {
            if (display.getText().isEmpty() || operator.isEmpty()) return;

            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        display.setText("Error");
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
                case "%":
                    result = firstNumber % secondNumber;
                    break;
            }

            display.setText(String.valueOf(result));
            operator = "";
        });

        
        grid.add(btn7, 0, 0);
        grid.add(btn8, 1, 0);
        grid.add(btn9, 2, 0);
        grid.add(btnAdd, 3, 0);

        grid.add(btn4, 0, 1);
        grid.add(btn5, 1, 1);
        grid.add(btn6, 2, 1);
        grid.add(btnSub, 3, 1);

        grid.add(btn1, 0, 2);
        grid.add(btn2, 1, 2);
        grid.add(btn3, 2, 2);
        grid.add(btnDiv, 3, 2);

        grid.add(btn0, 0, 3);
        grid.add(btnDot, 1, 3);
        grid.add(btnEqual, 2, 3);
        grid.add(btnMod, 3, 3);

        grid.add(btnCancel, 0, 4, 4, 1);

        VBox root = new VBox(10, display, grid);

        Scene scene = new Scene(root, 320, 450);

        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    private void setOperator(TextField display, String op) {
        if (display.getText().isEmpty()) return;

        firstNumber = Double.parseDouble(display.getText());
        operator = op;
        display.clear();
    }

    public static void main(String[] args) {
        launch();
    }
}