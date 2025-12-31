package academy.saver;

import academy.dto.Image;
import academy.dto.Pixel;
import academy.dto.configs.AppConfig;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LocalSaver implements Saver {
    private static final Logger LOGGER = LoggerFactory.getLogger(LocalSaver.class);
    private final Path path;

    public LocalSaver(AppConfig config) {
        this.path = config.outputPath();
    }

    @Override
    public void save(Image picture) throws RuntimeException {
        int width = picture.getPixels().length;
        int height = picture.getPixels()[0].length;

        BufferedImage image = postProcessImage(width, height, picture);
        saveImage(image);
    }

    // можно вынести в отдельный класс т.к нарушает srp но мне кажется что это будет оверинженирингом
    // и логически это сильно связано
    private BufferedImage postProcessImage(int width, int height, Image picture) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Pixel pixel = picture.getPixel(x, y);
                int r = pixel.getColor(0);
                int g = pixel.getColor(1);
                int b = pixel.getColor(2);

                int rgb = (r << 16) | (g << 8) | b;
                image.setRGB(x, y, rgb);
            }
        }
        return image;
    }

    private void saveImage(BufferedImage image) {
        try {
            ImageIO.write(image, "PNG", path.toFile());
            LOGGER.info("Изображение успешно сохранено");
            System.out.println("Изображение сохранено: " + path);
        } catch (IOException exception) {
            LOGGER.error("Ошибка сохранения изображения");
            throw new RuntimeException(exception);
        }
    }
}
