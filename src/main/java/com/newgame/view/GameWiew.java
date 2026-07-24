package com.newgame.view;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import com.newgame.model.GameModel;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class GameWiew {
    private Pane pane;
    public Image image;
    private ImageView imageFace;


     public void GameView(GameModel model) throws FileNotFoundException {
        image = new Image(new FileInputStream("src/main/resourses/face.png"));
        imageFace = new ImageView(image);
        imageFace.setFitHeight(100);
        imageFace.setFitWidth(100);
        imageFace.setPreserveRatio(true);



     }
}
