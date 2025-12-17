package academy;

import academy.dto.AffineFunction;
import academy.dto.Config;
import academy.dto.Picture;
import academy.dto.Pixel;
import academy.functions.NonLinearFunction;
import java.util.List;
import java.util.Map;

public class FractalFlameGenerator {
    private static final double MAX_X = 3.0;
    private static final double MIN_X = -3.0;
    private static final double MAX_Y = 3.0;
    private static final double MIN_Y = -3.0;
    private static final int NUMBER_OF_WARM_UP_ITERATIONS = 100;

    private final Picture picture;
    private final FunctionSelector selector;

    private final int width;
    private final int height;

    private final int iterationsCount;
    private final List<FractalFunction> fractalFunctions;

    public FractalFlameGenerator(Config config, Picture picture, FunctionSelector functionGenerator) {
        this.picture = picture;
        this.selector = functionGenerator;
        this.iterationsCount = config.iterationsCount();
        this.fractalFunctions = config.functions();

        this.width = config.width();
        this.height = config.height();
    }

    public Picture generate() {

        //selector.normalizationProbabilitiesNonLinearFunctions(nonLinearFunctions);

        double currentX = Math.random() * 2 - 1;
        double currentY = Math.random() * 2 - 1;
        int[] currentColor = new int[]{0, 0, 0};

        for (int i = -NUMBER_OF_WARM_UP_ITERATIONS; i < iterationsCount; i++) {

            FractalFunction fractalFunction = selector.selectFractalFunction(fractalFunctions);

            AffineFunction affineFunction = fractalFunction.affineFunction();
            NonLinearFunction nonLinearFunction = selector.selectNonLinearFunction(fractalFunction.nonLinearFunctions());

            Double[] newCoordinates = applyCoordinatesFunction(currentX, currentY, affineFunction, nonLinearFunction);
            currentX = newCoordinates[0];
            currentY = newCoordinates[1];

            int[] affineColor = affineFunction.color();
            calculateColor(affineColor, currentColor);

            if (i >= 0 && isInBorders(currentX, currentY)) {
                int[] pixels = convertingCoordinatesToPixelCoordinate(currentX, currentY);
                int pixelX = pixels[0];
                int pixelY = pixels[1];

                Pixel pixel = picture.getPixel(pixelX, pixelY);
                pixel.addColor(currentColor);
                pixel.addHits();
            }
        }
        return picture;
    }

    private boolean isInBorders(double x, double y) {
        return x < MAX_X && x > MIN_X && y < MAX_Y && y > MIN_Y;
    }

    //TODO другой класс обработки
    private void calculateColor(int[] affineColor, int[] currentColor) {
        currentColor[0] = (currentColor[0] + affineColor[0]) / 2;
        currentColor[1] = (currentColor[1] + affineColor[1]) / 2;
        currentColor[2] = (currentColor[2] + affineColor[2]) / 2;
    }


    //Другой класс?
    private int[] convertingCoordinatesToPixelCoordinate(double x, double y) {
        double scale_x = width / (MAX_X - MIN_X);
        double scale_y = height / (MAX_Y - MIN_Y);

        int pixelX = (int) ((x - MIN_X) * scale_x);
        int pixelY = height - 1 - (int) ((y - MIN_Y) * scale_y);

        return new int[]{pixelX, pixelY};
    }

    private Double[] applyCoordinatesFunction(double x, double y, AffineFunction affineFunction, NonLinearFunction nonLinearFunction) {

        double[] affineResult = applyAffineFunction(x, y, affineFunction);
        x = affineResult[0];
        y = affineResult[1];

        return nonLinearFunction.apply(x, y);
    }

    private double[] applyAffineFunction(double x, double y, AffineFunction affineFunction) {
        Map<String, Double> affineParams = affineFunction.params();

        double newX = affineParams.get("a") * x + affineParams.get("b") * y + affineParams.get("c");
        double newY = affineParams.get("d") * x + affineParams.get("e") * y + affineParams.get("f");

        return new double[]{newX, newY};
    }
}
