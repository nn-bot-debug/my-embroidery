package ua.kazmirchuk;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class WorkspacePane extends VBox {
    private final DrawBoard drawingBoard;
    private final StitchRenderer renderer;
    private final ColorPicker colorPicker;
    private final CheckBox hSymmetry;
    private final CheckBox vSymmetry;
    private EmbroideryPattern pattern;
    private final ToggleButton eraserToggle;

    public WorkspacePane(Runnable onBackToMenu) {
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setBackground(ResourceLoader.createBackground("/images/bg.png"));

        colorPicker = new ColorPicker(Color.BLACK);
        Button backButton = new Button("Повернутися");
        Button clean = new Button("Очистити");
        hSymmetry =  new CheckBox("Горизонтальна симетрія");
        vSymmetry =  new CheckBox("Вертикальна симетрія");
        Button save = new Button("Зберегти");
        Button load =  new Button("Завантажити");
        eraserToggle = new ToggleButton("Гумка");

        HBox tools = new HBox(15, backButton, colorPicker, hSymmetry, vSymmetry, clean, save , load, eraserToggle);
        tools.setAlignment(Pos.CENTER);

        drawingBoard = new DrawBoard(25, 25, 20);
        renderer = new StitchRenderer(drawingBoard.getGraphicsContext2D(), drawingBoard);
        pattern = new EmbroideryPattern(drawingBoard.getCols(), drawingBoard.getRows());

        drawingBoard.setOnMousePressed(this::handleMouseDrawing);
        drawingBoard.setOnMouseDragged(this::handleMouseDrawing);

        backButton.setOnAction(e -> onBackToMenu.run());
        clean.setOnAction(e -> {
            drawingBoard.clear();
            pattern = new EmbroideryPattern(drawingBoard.getCols(), drawingBoard.getRows());
        });
        save.setOnAction(e -> PatternFileManager.saveAsPng(drawingBoard));
        load.setOnAction(e -> {
            EmbroideryPattern loadedPattern = PatternFileManager.loadFromPng(drawingBoard);

            if (loadedPattern != null) {
                this.pattern = loadedPattern;
                drawingBoard.clear();

                for (int c = 0; c < pattern.getCols(); c++) {
                    for (int r = 0; r < pattern.getRows(); r++) {
                        Color color = pattern.getStitch(c, r);
                        if (color != null) {
                            renderer.drawCross(c, r, color);
                        }
                    }
                }
            }
        });

        getChildren().addAll(tools, drawingBoard);
    }
    private void handleMouseDrawing(MouseEvent event) {
        int col = (int) (event.getX() / drawingBoard.getCellSize());
        int row = (int) (event.getY() / drawingBoard.getCellSize());

        if (col < 0 || col >= drawingBoard.getCols() || row < 0 || row >= drawingBoard.getRows()) {
            return;
        }

        Color rawColor = colorPicker.getValue();
        Color color = Color.color(rawColor.getRed(), rawColor.getGreen(), rawColor.getBlue(), 1.0);

        drawAndStore(col, row, color);
        if (hSymmetry.isSelected()) {
            int mirroredCol = (drawingBoard.getCols() - 1) - col;
            drawAndStore(mirroredCol, row, color);
        }
        if (vSymmetry.isSelected()) {
            int mirroredRow = (drawingBoard.getRows() - 1) - row;
            drawAndStore(col, mirroredRow, color);
        }
        if (hSymmetry.isSelected() && vSymmetry.isSelected()) {
            int mirroredCol = (drawingBoard.getCols() - 1) - col;
            int mirroredRow = (drawingBoard.getRows() - 1) - row;
            drawAndStore(mirroredCol, mirroredRow, color);
        }
    }

    private void drawAndStore(int col, int row, Color color) {
        if (eraserToggle.isSelected()) {
            pattern.removeStitch(col, row);
            int cellSize = drawingBoard.getCellSize();
            drawingBoard.getGraphicsContext2D().clearRect(col * cellSize, row * cellSize, cellSize, cellSize);
            restoreGridLines(col, row);
        }else {
            pattern.setStitch(col, row, color);
            renderer.drawCross(col, row, color);
        }
    }

    private void restoreGridLines(int col, int row) {
        javafx.scene.canvas.GraphicsContext gc = drawingBoard.getGraphicsContext2D();
        int cellSize = drawingBoard.getCellSize();

        int x = col * cellSize;
        int y = row * cellSize;

        gc.setFill(Color.web("#ffffff", 0.5));
        gc.fillRect(x, y, cellSize, cellSize);

        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1.0);

        gc.strokeLine(x, y, x + cellSize, y); // верхня
        gc.strokeLine(x, y + cellSize, x + cellSize, y + cellSize); // нижня
        gc.strokeLine(x, y, x, y + cellSize); // ліва
        gc.strokeLine(x + cellSize, y, x + cellSize, y + cellSize); // права
    }
}
