package ua.kazmirchuk;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DrawBoard extends Canvas {
    private int cols;
    private int rows;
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

    public void resizeGrid(int newCols, int newRows) {
        this.cols = newCols;
        this.rows = newRows;
        setWidth(newCols * cellSize);
        setHeight(newRows * cellSize);
        clear();
    }

    private void drawEmptyGrid() {
        gc.setFill(Color.web("#ffffff", 0.5));
        gc.fillRect(0, 0, cols*cellSize, rows*cellSize);
        gc.setLineWidth(1.0);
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

    public void clear() {
        gc.clearRect(0, 0, getWidth(), getHeight());
        drawEmptyGrid();
    }

    public int getCols() {
        return cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCellSize() {
        return cellSize;
    }
}
