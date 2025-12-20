package academy.fractalgenerator;

import academy.Palette;
import academy.fractalgenerator.utils.FractalComponentSelector;
import academy.functions.AffineFunction;
import academy.dto.Config;
import academy.dto.Image;
import academy.dto.Pixel;
import academy.functions.nonlinearfunctions.AbstractFunction;
import academy.functions.nonlinearfunctions.NonLinearFunction;
import java.util.List;
import java.util.Map;

public class FractalFlameGenerator {
    private static final double BOUNDARY = 1.0;
    private static final int NUMBER_OF_WARM_UP_ITERATIONS = 100;

    private final Image picture;
    private final Palette palette;
    private final FractalComponentSelector selector;
    private final List<AbstractFunction> nonLinearFunctions;
    private final List<AffineFunction> affineFunctions;

    private final int width;
    private final int height;

    private final int iterationsCount;

    public FractalFlameGenerator(Config config, Image picture, FractalComponentSelector selector, Palette palette) {
        this.picture = picture;
        this.selector = selector;
        this.iterationsCount = config.iterationsCount();

        this.nonLinearFunctions = config.nonLinearFunctions();
        this.affineFunctions = config.affineFunctions();

        this.width = config.width();
        this.height = config.height();

        this.palette = palette;
    }

    public Image generate() {

        double[] startCoordinates = selector.selectStartCoordinates();
        double currentX = startCoordinates[0];
        double currentY = startCoordinates[1];
        double currentColor = selector.selectStartColor();

        for (int i = -NUMBER_OF_WARM_UP_ITERATIONS; i < iterationsCount; i++) {


            AffineFunction affineFunction = selector.selectAffineFunction(affineFunctions);
            NonLinearFunction nonLinearFunction = selector.selectNonLinearFunction(nonLinearFunctions);

            double affineColor = affineFunction.color();
            currentColor = (affineColor + currentColor) / 2;

            Double[] newCoordinates = applyCoordinatesFunction(currentX, currentY, affineFunction, nonLinearFunction);

            currentX = newCoordinates[0];
            currentY = newCoordinates[1];

            if (i > 0 && isInBorders(currentX, currentY)) {

                int[] pixels = convertingCoordinatesToPixelCoordinate(currentX, currentY);
                int pixelX = pixels[0];
                int pixelY = pixels[1];

                Pixel pixel = picture.getPixel(pixelX, pixelY);

                int[] rgbColor = palette.parseColorToRgb(currentColor);

                recalculatingColor(rgbColor, pixel);
                pixel.addHits();
            }
        }
        return picture;
    }

    private boolean isInBorders(double x, double y) {
        return x < BOUNDARY && x > -BOUNDARY && y < BOUNDARY && y > -BOUNDARY;
    }

    private void recalculatingColor(int[] rgbColor, Pixel currentPixel) {
        int[] currentColor = currentPixel.getColor();

        currentColor[0] = currentColor[0] + rgbColor[0];
        currentColor[1] = currentColor[1] + rgbColor[1];
        currentColor[2] = currentColor[2] + rgbColor[2];
    }


    private int[] convertingCoordinatesToPixelCoordinate(double x, double y) {
        double scale_x = width / 2.0 * BOUNDARY;
        double scale_y = height / 2.0 * BOUNDARY;

        int pixelX = (int) ((x + BOUNDARY) * scale_x);
        int pixelY = height - 1 - (int) ((y + BOUNDARY) * scale_y);

        return new int[]{pixelX, pixelY};
    }

    private Double[] applyCoordinatesFunction(double x, double y, AffineFunction affineFunction, NonLinearFunction nonLinearFunction) {

        double[] affineResult = applyAffineFunction(x, y, affineFunction);
        x = affineResult[0];
        y = affineResult[1];

        return nonLinearFunction.apply(x, y, affineFunction.params());
    }

    private double[] applyAffineFunction(double x, double y, AffineFunction affineFunction) {
        Map<String, Double> affineParams = affineFunction.params();

        double newX = affineParams.get("a") * x + affineParams.get("b") * y + affineParams.get("c");
        double newY = affineParams.get("d") * x + affineParams.get("e") * y + affineParams.get("f");

        return new double[]{newX, newY};
    }
}
