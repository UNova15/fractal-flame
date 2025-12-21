package academy.fractalgenerator;

import academy.fractalgenerator.utils.Palette;
import academy.dto.configs.FractalGeneratorConfig;
import academy.fractalgenerator.utils.FractalComponentSelector;
import academy.functions.AffineFunction;
import academy.dto.Image;
import academy.dto.Pixel;
import academy.functions.nonlinearfunctions.AbstractFunction;
import academy.functions.nonlinearfunctions.NonLinearFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;

public class FractalFlameGenerator implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(FractalFlameGenerator.class);

    private static final double BOUNDARY = 1.0;
    private static final int NUMBER_OF_WARM_UP_ITERATIONS = 100;
    private final int LOGGING_INTERVAL;

    private final Image picture;
    private final Palette palette;
    private final FractalComponentSelector selector;
    private final List<AbstractFunction> nonLinearFunctions;
    private final List<AffineFunction> affineFunctions;

    private final int height;
    private final double scaleX;
    private final double scaleY;

    private final int iterationsCount;

    public FractalFlameGenerator(FractalGeneratorConfig config) {
        this.picture = config.picture();
        this.selector = config.selector();
        this.palette = config.palette();

        this.nonLinearFunctions = config.nonLinearFunctions();
        this.affineFunctions = config.affineFunctions();

        this.height = config.height();
        this.iterationsCount = config.iterationsCount();

        this.scaleX = config.width() / 2.0 * BOUNDARY;
        this.scaleY = config.height() / 2.0 * BOUNDARY;
        LOGGING_INTERVAL = iterationsCount / 4;
    }

    @Override
    public void run() {

        double currentX = selector.selectStartCoordinates();
        double currentY = selector.selectStartCoordinates();

        double currentColor = selector.selectStartColor();

        for (int i = -NUMBER_OF_WARM_UP_ITERATIONS; i < iterationsCount; i++) {

            if (i % LOGGING_INTERVAL == 0) {
                LOGGER.info("Поток {} сделал {}% итераций", Thread.currentThread().getName(), (i / (double) iterationsCount) * 100);
            }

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
                accumulationColor(rgbColor, pixel);
                pixel.addHits();

            }
        }
        LOGGER.info("Поток {} сделал 100% итераций", Thread.currentThread().getName());
    }

    private boolean isInBorders(double x, double y) {
        return x < BOUNDARY && x > -BOUNDARY && y < BOUNDARY && y > -BOUNDARY;
    }

    private void accumulationColor(int[] rgbColor, Pixel currentPixel) {
        currentPixel.addColor(rgbColor);
    }


    private int[] convertingCoordinatesToPixelCoordinate(double x, double y) {
        int pixelX = (int) ((x + BOUNDARY) * scaleX);
        int pixelY = height - 1 - (int) ((y + BOUNDARY) * scaleY);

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
