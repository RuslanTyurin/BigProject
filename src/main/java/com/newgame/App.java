package com.newgame;

import java.beans.EventHandler;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

import javafx.stage.Stage;

public class App extends Application {

    private static final double WIDTH = 800;
    private static final double HEIGHT = 600;

    public void start(Stage primaryStage) throws FileNotFoundException {


        
       
        
        

        Pane pane = new Pane();
        pane.getChildren().add(imageView);

        pane.setOnMouseMoved(new javafx.event.EventHandler<MouseEvent>() {

            @Override
            public void handle(MouseEvent event) {
                imageView.setX(event.getX()-imageView.getFitHeight()/2);
                imageView.setY(event.getY()-imageView.getFitWidth()/2);
            }
            
        });

        
        
        Scene scene = new Scene(pane, WIDTH,HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Бодя уворачивается от членов");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}