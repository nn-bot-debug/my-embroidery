package ua.kazmirchuk;

import javafx.application.Application;
import javafx.scene.media.*;
import javafx.stage.Stage;

import java.util.Objects;

public class Main extends Application {
    private MediaPlayer mediaPlayer;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Створення схем української вишивки – Автор: Казмірчук Дарина");
        SceneManager sceneManager = new SceneManager(stage);
        sceneManager.switchToMainMenu();
        stage.show();
        try {
            String musicPath = Objects.requireNonNull(getClass().getResource("/music/trio.mp3")).toExternalForm();
            Media media = new Media(musicPath);
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            mediaPlayer.play();
        } catch (NullPointerException e) {
            System.err.println("Не вдалося знайти аудіофайл: /music/trio.mp3");
        } catch (Exception e) {
            System.err.println("Помилка ініціалізації медіаплеєра: " + e.getMessage());
        }
    }
}