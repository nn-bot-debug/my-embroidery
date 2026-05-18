package ua.kazmirchuk;


import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Objects;


public class Main extends Application {
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 550;
    private static final String BG_IMAGE_PATH = "/images/bg.png";
    private static final String NAME_IMAGE_PATH = "/images/name.png";

    public static void main(String[] args) {
        //launch створює спеціальний JavaFX Application Thread
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        StackPane root = createRootPane();
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);

        stage.setTitle("Моя вишивка");
        stage.setScene(scene);
        stage.show();
    }

    private StackPane createRootPane() {
        StackPane root = new StackPane();
        root.setBackground(createBackground());

        Button createNew = new Button("Створити вишивку");
        Button editExisting = new Button("Редагувати схему 'Дарина'");
        DrawBoard board = new DrawBoard(25, 25, 20);
        HBox hBox = new HBox(20, createNew, editExisting);
        hBox.setAlignment(Pos.BOTTOM_CENTER);
        ImageView nameView = createNameImageView();

        root.getChildren().addAll(hBox, nameView, board);
        StackPane.setAlignment(nameView, Pos.CENTER_LEFT);

        return root;
    }

    private Background createBackground() {
        Image backgroundImage = loadImage(BG_IMAGE_PATH);
        BackgroundSize size = new BackgroundSize(100, 100, true, true, true, true);

        BackgroundImage bgImageLayout = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                size
        );

        return new Background(bgImageLayout);
    }

    private ImageView createNameImageView() {
        Image nameImage = loadImage(NAME_IMAGE_PATH);
        ImageView nameView = new ImageView(nameImage);

        nameView.setPreserveRatio(true);
        nameView.setFitHeight(WINDOW_HEIGHT);

        return nameView;
    }

    private Image loadImage(String path) {
        String url = Objects.requireNonNull(getClass().getResource(path)).toExternalForm();
        return new Image(url);
    }
}