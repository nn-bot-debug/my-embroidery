package ua.kazmirchuk;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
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
        setBackground(ResourceLoader.createBackground("/images/bg.png"));
        setAlignment(Pos.CENTER);
        setSpacing(20);

        colorPicker = new ColorPicker(Color.BLACK);
        Button backButton = new Button("Повернутися");
        Button clean = new Button("Очистити");
        hSymmetry =  new CheckBox("Горизонтальна симетрія");
        vSymmetry =  new CheckBox("Вертикальна симетрія");
        Button save = new Button("Зберегти");
        Button load =  new Button("Завантажити");
        eraserToggle = new ToggleButton("Гумка");
        Button generateBtn = new Button("Замостити");

        HBox tools = new HBox(15, backButton, colorPicker, hSymmetry, vSymmetry, clean, save , load, eraserToggle, generateBtn);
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

        generateBtn.setOnAction(event -> {
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Генератор орнаменту");
            dialog.setHeaderText("Введіть розміри вашого базового фрагмента\n(він буде зчитаний з лівого верхнього кута):");

            Spinner<Integer> widthSpinner = new Spinner<>(1, drawingBoard.getCols(), 5);
            Spinner<Integer> heightSpinner = new Spinner<>(1, drawingBoard.getRows(), 5);

            CheckBox genHorizSym = new CheckBox("Горизонтальна симетрія");
            CheckBox genVertSym = new CheckBox("Вертикальна симетрія");

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.add(new Label("Ширина (хрестиків):"), 0, 0);
            grid.add(widthSpinner, 1, 0);
            grid.add(new Label("Висота (хрестиків):"), 0, 1);
            grid.add(heightSpinner, 1, 1);
            grid.add(genHorizSym, 0, 2, 2, 1);
            grid.add(genVertSym, 0, 3, 2, 1);

            dialog.getDialogPane().setContent(grid);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            dialog.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    int fragWidth = widthSpinner.getValue();
                    int fragHeight = heightSpinner.getValue();
                    boolean isHoriz = genHorizSym.isSelected();
                    boolean isVert = genVertSym.isSelected();

                    EmbroideryPattern fragment = new EmbroideryPattern(fragWidth, fragHeight);
                    for (int c = 0; c < fragWidth; c++) {
                        for (int r = 0; r < fragHeight; r++) {
                            Color color = pattern.getStitch(c, r);
                            if (color != null) {
                                fragment.setStitch(c, r, color);
                            }
                        }
                    }

                    this.pattern = PatternGenerator.generate(
                            fragment,
                            drawingBoard.getCols(),
                            drawingBoard.getRows(),
                            isHoriz,
                            isVert
                    );
                    redrawAll();
                }
            });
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

        redrawAll();
    }

    private void drawAndStore(int col, int row, Color color) {
        if (eraserToggle.isSelected()) {
            pattern.removeStitch(col, row);
        } else {
            pattern.setStitch(col, row, color);
        }
    }

    private void redrawAll() {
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

    public void loadFromResource(String path) {
        EmbroideryPattern loadedPattern = PatternFileManager.loadFromResource(path, drawingBoard);

        if (loadedPattern != null) {
            this.pattern = loadedPattern;
            redrawAll();
        }
    }
}
