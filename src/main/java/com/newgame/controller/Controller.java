package com.newgame.controller;

import com.newgame.model.GameModel;
import com.newgame.view.GameWiew;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class Controller {
    private GameModel model;
    private GameWiew view;




    public Controller(GameModel model, GameWiew view) {
        this.model = model;
        this.view = view;

        // Получаем Pane из вида, чтобы вешать обработчики событий
        javafx.scene.layout.Pane pane = view.getPane();

        // --- Движение мыши: обновляем позицию лица в модели ---
        pane.setOnMouseMoved(new javafx.event.EventHandler<MouseEvent>() {
            public void handle(MouseEvent e) {
                model.face.setPosition(e.getX(), e.getY());
            }
        });

        // --- Клик мыши: перезапуск игры ---
        pane.setOnMouseClicked(new javafx.event.EventHandler<MouseEvent>() {
            public void handle(MouseEvent e) {
                if (model.gameOver) {
                    model.reset();
                }
            }
        });

        // --- Пробел: перезапуск игры ---
        pane.setOnKeyPressed(new javafx.event.EventHandler<KeyEvent>() {
            public void handle(KeyEvent e) {
                if (e.getCode() == KeyCode.SPACE && model.gameOver) {
                    model.reset();
                }
            }
        });

        // Pane должен принимать фокус для клавиатуры
        pane.setFocusTraversable(true);
        pane.requestFocus();

        // --- Игровой цикл через Timeline ---
        // Timeline + KeyFrame — есть в справочнике.
        // Каждые 16мс (~60 FPS): обновляем модель, рисуем вид.
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(16),
                new javafx.event.EventHandler<javafx.event.ActionEvent>() {
                    public void handle(javafx.event.ActionEvent e) {
                        model.update();
                        view.render(model);
                    }
                }
        ));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
