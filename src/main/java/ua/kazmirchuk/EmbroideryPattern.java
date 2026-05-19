package ua.kazmirchuk;

import javafx.scene.paint.Color;

public class EmbroideryPattern {
    private final int cols;
    private final int rows;
    private final Color[][] grid;

    public EmbroideryPattern(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.grid = new Color[cols][rows];
    }

    public void setStitch(int col, int row, Color color) {
        if (isValidCoordinate(col, row)) {
            grid[col][row] = color;
        }
    }

    public void removeStitch(int col, int row) {
        if (isValidCoordinate(col, row)) {
            grid[col][row] = null;
        }
    }

    public Color getStitch(int col, int row) {
        if (isValidCoordinate(col, row)) {
            return grid[col][row];
        }
        return null;
    }

    public int getCols() { return cols; }
    public int getRows() { return rows; }

    private boolean isValidCoordinate(int col, int row) {
        return col >= 0 && col < cols && row >= 0 && row < rows;
    }
}
