package ua.kazmirchuk;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Створення схем української вишивки – Автор: Казмірчук Дарина");
        SceneManager sceneManager = new SceneManager(stage);
        sceneManager.switchToMainMenu();
        stage.show();
    }
}