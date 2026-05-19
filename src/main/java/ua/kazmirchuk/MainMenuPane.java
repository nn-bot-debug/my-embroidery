package ua.kazmirchuk;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class MainMenuPane extends StackPane {
    public MainMenuPane(Runnable onStartDrawing) {
        setBackground(ResourceLoader.createBackground("/images/bg.png"));

        Button createNew = new Button("Створити вишивку");
        Button editExisting = new Button("Редагувати схему 'Дарина'");

        HBox hBox = new HBox(20, createNew, editExisting);
        hBox.setAlignment(Pos.BOTTOM_CENTER);

        DrawBoard board = new DrawBoard(25, 25, 20);

        ImageView nameView = new ImageView(ResourceLoader.loadImage("/images/name.png"));
        nameView.setPreserveRatio(true);
        nameView.setFitHeight(550);

        createNew.setOnAction(event -> onStartDrawing.run());

        getChildren().addAll(hBox, nameView, board);
        StackPane.setAlignment(nameView, Pos.CENTER_LEFT);
    }
}
