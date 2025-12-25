package academy.fractalgenerator.postprocessing;

import academy.dto.Image;
import academy.dto.Pixel;

import static java.lang.Math.*;

public class ColorHandler {
    private static final double DEFAULT_GAMMA = 2.2;
    private final double gamma;

    public ColorHandler(double gamma) {
        this.gamma = gamma;
    }

    public ColorHandler() {
        this.gamma = DEFAULT_GAMMA;
    }

    public void handle(Image picture) {
        double maxColor = findMaxColor(picture);

        for (Pixel[] pixels : picture.getPixels()) {
            for (Pixel pixel : pixels) {
                handlePixel(pixel, maxColor);
            }
        }
    }

    private void handlePixel(Pixel pixel, double maxColor) {
        int alpha = pixel.getTransparency();

        if (alpha > 0) {
            double scale = log(alpha) / alpha;
            int countOfColors = pixel.getCountOfColors();

            double[] newColor = new double[countOfColors];

            for (int i = 0; i < countOfColors; i++) {
                int channelColor = pixel.getColor(i);
                double scaled = scale * channelColor;
                newColor[i] = scaled / maxColor;
            }

            if (gamma != 0) {
                applyGammaCorrections(newColor);
            }

            int[] normalized = normalizationPixels(newColor);
            pixel.setColor(normalized);
        } else {
            pixel.setColor(new int[]{0, 0, 0});
        }


    }

    private double findMaxColor(Image picture) {
        double maxColor = 0.0;

        for (Pixel[] pixels : picture.getPixels()) {
            for (Pixel pixel : pixels) {
                double alpha = pixel.getTransparency();

                if (alpha > 0) {
                    double scale = log(alpha) / alpha;

                    for (int i = 0; i < pixel.getCountOfColors(); i++) {
                        double scaled = pixel.getColor(i) * scale;

                        if (scaled > maxColor) {
                            maxColor = scaled;
                        }
                    }
                }
            }
        }

        return maxColor > 0 ? maxColor : 1;
    }

    private void applyGammaCorrections(double[] color) {
        for (int i = 0; i < color.length; i++) {
            color[i] = pow(color[i], 1.0 / gamma);
        }
    }

    private int[] normalizationPixels(double[] color) {
        int[] finalColor = new int[color.length];

        for (int i = 0; i < color.length; i++) {
            finalColor[i] = (int) (color[i] * 255);
        }

        return finalColor;
    }
}
