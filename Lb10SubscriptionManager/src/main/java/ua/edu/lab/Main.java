package ua.edu.lab;

import javafx.application.Application;
import javafx.stage.Stage;

import ua.edu.lab.controller.MainController;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        MainController controller = new MainController();
        controller.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}