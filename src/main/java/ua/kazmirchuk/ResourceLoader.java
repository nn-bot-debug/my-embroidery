package ua.kazmirchuk;

import javafx.scene.image.Image;
import javafx.scene.layout.*;

import java.util.Objects;

public class ResourceLoader {
    public static Background createBackground(String imagePath) {
        Image backgroundImage = loadImage(imagePath);
        BackgroundSize size = new BackgroundSize(100, 100, true, true, true, true);

        BackgroundImage bgImageLayout = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                size
        );

        return new Background(bgImageLayout);
    }

    public static Image loadImage(String path) {
        String url = Objects.requireNonNull(ResourceLoader.class.getResource(path)).toExternalForm();
        return new Image(url);
    }
}
