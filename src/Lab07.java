//https://github.com/Alex2492595/Lab07

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import javafx.animation.PathTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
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
        
        Circle objectA = new Circle();
        objectA.setRadius(30);
        objectA.setLayoutX(50);
        objectA.setLayoutY(50);
        objectA.setFill(Color.BLUEVIOLET);
        
        Path path = new Path();
        path.getElements().add (new MoveTo (50, 50));
        path.getElements().add (new LineTo (620, 50));
        path.getElements().add (new LineTo (620, 300));
        path.getElements().add (new LineTo (50, 300));
        path.getElements().add (new LineTo (50, 50));
        
        PathTransition pathTrans = new PathTransition();
        pathTrans.setNode(objectA);
        pathTrans.setPath(path);
        pathTrans.setDuration(Duration.millis(3000));
        pathTrans.setCycleCount(Timeline.INDEFINITE);
        pathTrans.play();
        
        root.getChildren().addAll(objectA);
        
        Scene scene = new Scene(root, 800, 800);
        
        stage.setScene(scene);
        stage.show();
    }
}
