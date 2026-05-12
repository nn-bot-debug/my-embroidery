package ua.kazmirchuk;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args) {
        //launch створює спеціальний JavaFX Application Thread
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Button startButton = new Button("Start");

        StackPane root = new StackPane();
        root.getChildren().add(startButton);

        Scene scene = new Scene(root, 1000, 550);

        stage.setTitle("Моя вишивка");
        stage.setScene(scene);
        stage.show();
    }
}