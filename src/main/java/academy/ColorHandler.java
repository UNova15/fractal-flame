package academy;

import academy.dto.Picture;
import academy.dto.Pixel;

import static java.lang.Math.*;

public class ColorHandler {

    public void handle(Picture picture) {
        for (Pixel[] pixels : picture.getPixels()) {
            for (Pixel pixel : pixels) {
                handlePixel(pixel);
            }
        }
    }

    private void handlePixel(Pixel pixel) {
        double transparency = log(pixel.getCountOfHits() + 1);
        pixel.setTransparency(transparency);
    }

}
