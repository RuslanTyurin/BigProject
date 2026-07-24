package com.newgame.model;

public class GameModel {
     // Размеры экрана
    public double screenWidth;
    public double screenHeight;

    public Face face;
    public boolean gameOver = false;
    public int score = 0;
    public int frameCount = 0;


     public GameModel(double width, double height) {
        this.screenWidth = width;
        this.screenHeight = height;
        this.face = new Face(width / 2, height / 2, 30);
    }

    public void update() {
        if (gameOver) {
            return;
        }

        frameCount++;
        score++;

      

        


        // Проверка столкновений
        if (face.x < 10){
            gameOver = true;

        }
    }

    public void reset() {
        face.setX(screenWidth / 2);
        face.setY(screenHeight / 2);
        
        score = 0;
        frameCount = 0;
        gameOver = false;
    }




}
