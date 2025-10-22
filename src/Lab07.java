//https://github.com/Alex2492595/Lab07

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 07
 * 22/10/2025
 */
public class Lab07 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();
        
        Button startBtn = new Button("Start");
        Button resetBtn = new Button("Reset");
        Button exitBtn = new Button("Exit");
        
        startBtn.setTranslateX(300);
        startBtn.setTranslateY(720);
        startBtn.setScaleX(2);
        startBtn.setScaleY(2);
        
        resetBtn.setTranslateX(400);
        resetBtn.setTranslateY(720);
        resetBtn.setScaleX(2);
        resetBtn.setScaleY(2);
        
        exitBtn.setTranslateX(500);
        exitBtn.setTranslateY(720);
        exitBtn.setScaleX(2);
        exitBtn.setScaleY(2);
        
        Circle objectA = new Circle();
        objectA.setRadius(30);
        objectA.setLayoutX(50);
        objectA.setLayoutY(50);
        objectA.setFill(Color.BLUEVIOLET);
        
        Ellipse objectB = new Ellipse();
        objectB.setRadiusX(60);
        objectB.setRadiusY(30);
        objectB.setLayoutX(400);
        objectB.setLayoutY(350);
        objectB.setFill(Color.GREEN);
        
        Path path = new Path();
        path.getElements().add (new MoveTo (50, 50));
        path.getElements().add (new LineTo (620, 50));
        path.getElements().add (new LineTo (620, 570));
        path.getElements().add (new LineTo (50, 570));
        path.getElements().add (new LineTo (50, 50));
        
        PathTransition pathTrans = new PathTransition();
        pathTrans.setNode(objectA);
        pathTrans.setPath(path);
        pathTrans.setDuration(Duration.millis(8000));
        pathTrans.setInterpolator(Interpolator.LINEAR);
        
        FadeTransition fadeTrans = new FadeTransition();
        fadeTrans.setNode(objectB);
        fadeTrans.setDuration(Duration.millis(2000));
        fadeTrans.setInterpolator(Interpolator.LINEAR);
        fadeTrans.setFromValue(1);
        fadeTrans.setToValue(0.4);
        
        ScaleTransition scaleTrans = new ScaleTransition();
        scaleTrans.setNode(objectB);
        scaleTrans.setDuration(Duration.millis(2000));
        scaleTrans.setInterpolator(Interpolator.LINEAR);
        scaleTrans.setToX(2);
        scaleTrans.setToY(2);
        
        RotateTransition rotateTrans = new RotateTransition();
        rotateTrans.setNode(objectB);
        rotateTrans.setDuration(Duration.millis(2000));
        rotateTrans.setInterpolator(Interpolator.LINEAR);
        rotateTrans.setFromAngle(180);
        rotateTrans.setToAngle(90);
        
        TranslateTransition translateTrans = new TranslateTransition();
        translateTrans.setNode(objectB);
        translateTrans.setDuration(Duration.millis(2000));
        translateTrans.setInterpolator(Interpolator.LINEAR);
        translateTrans.setToX(-150);
        translateTrans.setToY(-150);
        
        SequentialTransition seqTrans = new SequentialTransition(fadeTrans, scaleTrans, rotateTrans, translateTrans);
        
        startBtn.setOnAction(e -> {
            pathTrans.play();
            seqTrans.play();
        });
        
        resetBtn.setOnAction(e -> {
            pathTrans.playFrom(Duration.ZERO);
            seqTrans.playFrom(Duration.ZERO);
        });
        
        exitBtn.setOnAction(e -> {
            pathTrans.stop();
            seqTrans.stop();
        });
        
        root.getChildren().addAll(objectA, objectB, startBtn, resetBtn, exitBtn);
        
        Scene scene = new Scene(root, 800, 800);
        
        stage.setScene(scene);
        stage.show();
    }
}
