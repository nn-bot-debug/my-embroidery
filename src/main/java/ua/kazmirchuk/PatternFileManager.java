package ua.kazmirchuk;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class PatternFileManager {

    public static void saveAsPng(DrawBoard board) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Зберегти вишивку");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = fileChooser.showSaveDialog(board.getScene().getWindow());

        if (file != null) {
            try {
                double currentScaleX = board.getScaleX();
                double currentScaleY = board.getScaleY();

                board.setScaleX(1.0);
                board.setScaleY(1.0);

                SnapshotParameters params = new SnapshotParameters();
                params.setFill(Color.TRANSPARENT);
                WritableImage image = new WritableImage((int) board.getWidth(), (int) board.getHeight());
                board.snapshot(params, image);

                ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
                System.out.println("Збережено у PNG!");

                board.setScaleX(currentScaleX);
                board.setScaleY(currentScaleY);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static EmbroideryPattern loadFromPng(DrawBoard board) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Відкрити вишивку");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = fileChooser.showOpenDialog(board.getScene().getWindow());

        if (file != null) {
            Image image = new Image(file.toURI().toString());
            return createPatternFromImage(image, board);
        }
        return null;
    }

    public static EmbroideryPattern loadFromResource(String path, DrawBoard board) {
        try {
            Image image = ResourceLoader.loadImage(path);
            return createPatternFromImage(image, board);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static EmbroideryPattern createPatternFromImage(Image image, DrawBoard board) {
        PixelReader reader = image.getPixelReader();
        int cellSize = board.getCellSize();

        int cols = (int) (image.getWidth() / cellSize);
        int rows = (int) (image.getHeight() / cellSize);

        EmbroideryPattern pattern = new EmbroideryPattern(cols, rows);

        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                int centerX = c * cellSize + (cellSize / 2);
                int centerY = r * cellSize + (cellSize / 2);

                if (centerX < image.getWidth() && centerY < image.getHeight()) {
                    Color pixelColor = reader.getColor(centerX, centerY);
                    if (isStitchColor(pixelColor)) {
                        pattern.setStitch(c, r, pixelColor);
                    }
                }
            }
        }
        return pattern;
    }

    private static boolean isStitchColor(Color color) {
        return color.getOpacity() > 0.8;
    }
}
