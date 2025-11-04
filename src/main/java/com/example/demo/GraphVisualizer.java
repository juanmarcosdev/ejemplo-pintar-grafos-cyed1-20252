package com.example.demo;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.example.demo.structures.Graph;

public class GraphVisualizer extends Application {
    private Graph graph;

    @Override
    public void start(Stage primaryStage) {
        graph = new Graph();
        for (int i = 0; i < 5; i++) graph.addVertex(i);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 0);

        Pane pane = new Pane();

        Map<Integer, Circle> nodeCircles = new java.util.HashMap<>();
        double centerX = 300, centerY = 300, radius = 200;
        int n = graph.getVertices().size();
        int i = 0;


        List<Color> colors = Arrays.asList(
                Color.RED,
                Color.GREEN,
                Color.BLUE,
                Color.ORANGE,
                Color.PURPLE
        );


        for (int v : graph.getVertices()) {
            double angle = 2 * Math.PI * i / n;
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);
            Circle circle = new Circle(x, y, 20, Color.LIGHTBLUE);
            nodeCircles.put(v, circle);
            pane.getChildren().add(circle);
            i++;
        }


        for (int v : graph.getVertices()) {
            Circle c1 = nodeCircles.get(v);
            List<Integer> neighbors = graph.getNeighbors(v);
            for (int w : neighbors) {
                if (v < w) {
                    Circle c2 = nodeCircles.get(w);
                    Line line = new Line(
                            c1.getCenterX(), c1.getCenterY(),
                            c2.getCenterX(), c2.getCenterY()
                    );
                    pane.getChildren().add(line);
                }
            }
        }


        Timeline timeline = new Timeline();
        timeline.setCycleCount(1);


        List<Integer> orderedVertices = new ArrayList<>(graph.getVertices());
        orderedVertices.sort(Integer::compareTo);

        for (int idx = 0; idx < orderedVertices.size(); idx++) {
            final int vertexIndex = idx;
            final int vertexId = orderedVertices.get(idx);
            final Color color = colors.get(idx % colors.size());
            KeyFrame kf = new KeyFrame(
                    Duration.seconds(4L * idx),
                    e -> nodeCircles.get(vertexId).setFill(color)
            );
            timeline.getKeyFrames().add(kf);
        }

        timeline.play();

        Scene scene = new Scene(pane, 600, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Visualización de Grafo");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
