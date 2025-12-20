package academy.saver;

import academy.dto.Image;
import academy.dto.Pixel;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Saver {

    public void save(String filename, Image picture, int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Pixel pixel = picture.getPixel(x, y);
                int r = colorLimitation(pixel.getColor()[0]);
                int g = colorLimitation(pixel.getColor()[1]);
                int b = colorLimitation(pixel.getColor()[2]);

                int rgb = (r << 16) | (g << 8) | b;
                image.setRGB(x, y, rgb);
            }
        }

        try {
            ImageIO.write(image, "PNG", new File(filename));
            System.out.println("Изображение сохранено: " + filename);
        } catch (Exception e) {
            //логирование
        }

    }

    private int colorLimitation(int color) {
        return Math.max(0, Math.min(color, 255));
    }
}
