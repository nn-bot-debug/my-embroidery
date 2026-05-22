package ua.kazmirchuk;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 550;

    private final Stage stage;
    private Scene scene;

    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    public void switchToMainMenu() {
        MainMenuPane menu = new MainMenuPane(
                this::switchToWorkspace,
                () -> switchToWorkspaceWithPattern("/images/daryna_pattern.png")
        );
        updateScene(menu);
    }

    public void switchToWorkspace() {
        WorkspacePane workspace = new WorkspacePane(this::switchToMainMenu);
        updateScene(workspace);
    }

    public void switchToWorkspaceWithPattern(String resourcePath) {
        WorkspacePane workspace = new WorkspacePane(this::switchToMainMenu);
        workspace.loadFromResource(resourcePath);
        updateScene(workspace);
    }

    private void updateScene(Parent root) {
        if(scene == null) {
            scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
            stage.setScene(scene);
        } else {
            scene.setRoot(root);
        }
    }
}
