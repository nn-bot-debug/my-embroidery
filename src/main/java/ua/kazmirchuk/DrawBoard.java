package ua.kazmirchuk;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DrawBoard extends Canvas {
    private final int cols;
    private final int rows;
    private final int cellSize;
    private final GraphicsContext gc;


    public DrawBoard(int cols, int rows, int cellSize) {
        super(cols*cellSize, rows * cellSize);
        this.cols = cols;
        this.rows = rows;
        this.cellSize = cellSize;
        this.gc = getGraphicsContext2D();
        drawEmptyGrid();
    }

    private void drawEmptyGrid() {
        gc.setFill(Color.web("#ffffff", 0.5));
        gc.fillRect(0, 0, cols*cellSize, rows*cellSize);
        gc.setStroke(Color.LIGHTGRAY);
        for(int row = 0; row <= rows; row++){
            int y  = row*cellSize;
            gc.strokeLine(0, y, cols*cellSize, y);
        }
        for(int col = 0; col <= cols; col++){
            int x  = col*cellSize;
            gc.strokeLine(x, 0, x, rows*cellSize);
        }
    }

    public void drawCross(int x, int y, Color color) {
        if (x < 0 || y < 0 || x >= cols || y >= rows) {
            return;
        }
        gc.setStroke(color);
        int px = x * cellSize;
        int py = y * cellSize;
        gc.strokeLine(px, py, px + cellSize, py + cellSize);
        gc.strokeLine(px, py + cellSize, px + cellSize, py);
    }
}
