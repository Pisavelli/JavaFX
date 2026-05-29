package com.example.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Exemplo1 extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Este é o meu exemplo em JavaFX");
        Label lbl1 = new Label("Este é o meu primeiro teste de JavaFX");
        lbl1.setFont(new Font("Arial", 24));
        lbl1.setAlignment(Pos.CENTER);
        Scene scene = new Scene(lbl1, 500, 300);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
