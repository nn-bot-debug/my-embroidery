package ua.kazmirchuk;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 550;

    private Scene mainScene;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        mainScene = new Scene(openMainMenu(), WINDOW_WIDTH, WINDOW_HEIGHT);

        stage.setTitle("Створення схем української вишивки – Автор: Казмірчук Дарина");
        stage.setScene(mainScene);
        stage.show();
    }

    private MainMenuPane openMainMenu() {
        return new MainMenuPane(() -> mainScene.setRoot(openWorkspace()));
    }

    private WorkspacePane openWorkspace() {
        return new WorkspacePane(() -> mainScene.setRoot(openMainMenu()));
    }
}