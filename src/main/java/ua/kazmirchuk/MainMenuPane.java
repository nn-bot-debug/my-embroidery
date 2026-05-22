package ua.kazmirchuk;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class MainMenuPane extends StackPane {
    private final DrawBoard board;
    private final StitchRenderer renderer;

    public MainMenuPane(Runnable onStartDrawing, Runnable onEditExisting) {
        setBackground(ResourceLoader.createBackground("/images/bg.png"));
        ImageView nameView = new ImageView(ResourceLoader.loadImage("/images/name.png"));
        nameView.setPreserveRatio(true);
        nameView.setFitHeight(550);

        board = new DrawBoard(25, 25, 20);
        renderer = new StitchRenderer(board.getGraphicsContext2D(), board);

        Button createNew = new Button("Створити вишивку");
        Button editExisting = new Button("Редагувати схему 'Дарина'");

        HBox hBox = new HBox(20, createNew, editExisting);
        hBox.setAlignment(Pos.BOTTOM_CENTER);

        createNew.setOnAction(event -> onStartDrawing.run());
        editExisting.setOnAction(event -> onEditExisting.run());

        getChildren().addAll(nameView, board, hBox);
        StackPane.setAlignment(nameView, Pos.CENTER_LEFT);

        startAnimatedDrawing();
    }

    private void startAnimatedDrawing() {
        EmbroideryPattern loadedPattern = PatternFileManager.loadFromResource("/images/daryna_pattern.png", board);

        if (loadedPattern != null) {
            board.clear();

            List<Point2D> stitches = new ArrayList<>();
            for (int c = 0; c < loadedPattern.getCols(); c++) {
                for (int r = 0; r < loadedPattern.getRows(); r++) {
                    if (loadedPattern.getStitch(c, r) != null) {
                        stitches.add(new Point2D(c, r));
                    }
                }
            }

            Timeline timeline = new Timeline();
            KeyFrame keyFrame = getKeyFrame(stitches, loadedPattern, timeline);

            timeline.getKeyFrames().add(keyFrame);
            timeline.setCycleCount(stitches.size());
            timeline.play();
        }
    }

    private KeyFrame getKeyFrame(List<Point2D> stitches, EmbroideryPattern loadedPattern, Timeline timeline) {
        final int[] currentIndex = {0};

        return new KeyFrame(Duration.millis(30), event -> {
            if (currentIndex[0] < stitches.size()) {
                Point2D stitch = stitches.get(currentIndex[0]);
                int c = (int) stitch.getX();
                int r = (int) stitch.getY();
                Color color = loadedPattern.getStitch(c, r);

                renderer.drawCross(c, r, color);
                currentIndex[0]++;
            } else {
                timeline.stop();
            }
        });
    }
}
