package ua.kazmirchuk;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class StitchRenderer {
    private final GraphicsContext gc;
    private final int cellSize;
    private final int cols;
    private final int rows;
    private final int padding = 3;

    public StitchRenderer(GraphicsContext gc, DrawBoard drawBoard) {
        this.gc = gc;
        this.cellSize = drawBoard.getCellSize();
        this.cols = drawBoard.getCols();
        this.rows = drawBoard.getRows();
    }

    public void drawCross(int x, int y, Color color) {
        if (x < 0 || y < 0 || x >= cols || y >= rows) {
            return;
        }
        gc.setStroke(color);
        gc.setLineWidth(5);
        gc.setLineCap(javafx.scene.shape.StrokeLineCap.ROUND);
        int px = x * cellSize;
        int py = y * cellSize;
        gc.strokeLine(
                px + padding,
                py + padding,
                px + cellSize - padding,
                py + cellSize - padding
        );
        gc.strokeLine(
                px + padding,
                py + cellSize - padding,
                px + cellSize - padding,
                py + padding
        );
    }
}
