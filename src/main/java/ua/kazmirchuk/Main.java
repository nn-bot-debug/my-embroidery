package ua.kazmirchuk;

import javafx.application.Application;
import javafx.scene.media.*;
import javafx.stage.Stage;

import java.util.Objects;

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
        String musicPath = Objects.requireNonNull(getClass().getResource("/music/trio.mp3")).toExternalForm();
        Media media = new Media(musicPath);
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }
}