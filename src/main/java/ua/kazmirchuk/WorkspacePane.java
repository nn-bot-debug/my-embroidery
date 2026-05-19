package ua.kazmirchuk;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class WorkspacePane extends VBox {
    public WorkspacePane(Runnable onBackToMenu) {
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setBackground(ResourceLoader.createBackground("/images/bg.png"));

        ColorPicker colorPicker = new ColorPicker(Color.BLACK);
        Button backButton = new Button("Повернутися");

        HBox tools = new HBox(15, backButton, colorPicker);
        tools.setAlignment(Pos.CENTER);

        DrawBoard drawingBoard = new DrawBoard(25, 25, 20);
        StitchRenderer renderer = new StitchRenderer(drawingBoard.getGraphicsContext2D(), drawingBoard);

        drawingBoard.setOnMouseClicked(event -> {
            int col = (int) (event.getX() / drawingBoard.getCellSize());
            int row = (int) (event.getY() / drawingBoard.getCellSize());
            renderer.drawCross(col, row, colorPicker.getValue());
        });

        backButton.setOnAction(e -> onBackToMenu.run());

        getChildren().addAll(tools, drawingBoard);
    }
}
