package ua.kazmirchuk;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.GridPane;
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
                this::switchToWorkspaceWithDialog,
                () -> switchToWorkspaceWithPattern("/images/daryna_pattern.png")
        );
        updateScene(menu);
    }

    public void switchToWorkspaceWithDialog() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Нова вишивка");
        dialog.setHeaderText("Задайте розмір нового полотна:");

        Spinner<Integer> widthSpinner = new Spinner<>(5, 100, 25);
        Spinner<Integer> heightSpinner = new Spinner<>(5, 100, 25);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Ширина (в хрестиках):"), 0, 0);
        grid.add(widthSpinner, 1, 0);
        grid.add(new Label("Висота (в хрестиках):"), 0, 1);
        grid.add(heightSpinner, 1, 1);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                int cols = widthSpinner.getValue();
                int rows = heightSpinner.getValue();
                switchToWorkspace(cols, rows);
            }
        });
    }

    public void switchToWorkspace(int cols, int rows) {
        WorkspacePane workspace = new WorkspacePane(this::switchToMainMenu, cols, rows);
        updateScene(workspace);
    }

    public void switchToWorkspaceWithPattern(String resourcePath) {
        WorkspacePane workspace = new WorkspacePane(this::switchToMainMenu, 25, 25);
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
