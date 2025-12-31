package academy.servicetests;

import static org.junit.jupiter.api.Assertions.*;

import academy.dto.Image;
import academy.dto.Pixel;
import academy.fractalgenerator.postprocessing.ColorHandler;
import org.junit.jupiter.api.Test;

public class ColorHandlerTest {

    @Test
    void handle_givePixel_returnNormalizationImage() {
        Image image = new Image(1, 1);
        Pixel pixel = image.getPixel(0, 0);
        pixel.addColor(new int[] {255, 255, 255});
        pixel.addColor(new int[] {255, 255, 255});
        pixel.addColor(new int[] {255, 255, 255});

        ColorHandler handler = new ColorHandler(0);
        handler.handle(image);

        for (int i = 0; i < pixel.getCountOfColors(); i++) {
            int colorChannel = pixel.getColor(i);
            assertTrue(colorChannel <= 255 && colorChannel >= 0);
        }
    }

    @Test
    void handle_givePixelWithTransparencyIsZero_returnZeroColorPixel() {
        Image image = new Image(1, 1);
        Pixel pixel = image.getPixel(0, 0);
        pixel.setTransparency(0);

        ColorHandler handler = new ColorHandler(0);
        handler.handle(image);

        for (int i = 0; i < pixel.getCountOfColors(); i++) {
            int colorChannel = pixel.getColor(i);
            assertEquals(0, colorChannel);
        }
    }

    @Test
    void handle_giveGammaCorrectionValue_shouldApplyGammaCorrection() {
        Image image1 = new Image(20, 20);
        Image image2 = new Image(20, 20);

        ColorHandler handler1 = new ColorHandler(1.0);
        handler1.handle(image1);

        ColorHandler handler2 = new ColorHandler(2.0);
        handler2.handle(image1);

        for (int i = 0; i < image1.getPixels().length; i++) {
            for (int j = 0; j < image1.getPixels()[0].length; j++) {
                Pixel pixel1 = image1.getPixel(i, j);
                Pixel pixel2 = image2.getPixel(i, j);

                assertNotEquals(pixel2, pixel1);
            }
        }
    }
}
