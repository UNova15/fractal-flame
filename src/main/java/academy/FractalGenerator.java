package academy;

import academy.dto.AffineParam;
import academy.dto.Config;
import academy.dto.Functions;
import academy.dto.Picture;
import academy.dto.Pixel;
import java.util.ArrayList;
import java.util.Random;

public class FractalGenerator {
    private static final double MAX_X = 3.0;
    private static final double MIN_X = -3.0;
    private static final double MAX_Y = 3.0;
    private static final double MIN_Y = -3.0;
    private static final int BURN_IN = 100;

    private Config config;
    private Picture picture;

    public FractalGenerator(Config config,Picture picture) {
        this.config = config;
        this.picture = picture;
    }

    public Picture generate() {
        Random random = new Random(config.seed());

        int maxHeight = config.height();
        int maxWidth = config.width();

        double currentX = 0;
        double currentY = 0;
        int[] currentColor = new int[]{0, 0, 0};

        //прожиг
        for (int i = 0; i <= BURN_IN; i++) {
            int randomTransformation = selectAffineTransformation(random, config.affineParams());

            double[] newCoordinates = applyCoordinatesTransformation(currentX, currentY, randomTransformation);
            currentX = newCoordinates[0];
            currentY = newCoordinates[1];

            int[] affineColor = config.affineParams().get(randomTransformation).color();
            currentColor[0] = (currentColor[0] + affineColor[0]) / 2;
            currentColor[1] = (currentColor[1] + affineColor[1]) / 2;
            currentColor[2] = (currentColor[2] + affineColor[2]) / 2;
        }


        for (int i = 0; i < config.iterationsCount(); i++) {
            int randomTransformation = selectAffineTransformation(random, config.affineParams());

            double[] newCoordinates = applyCoordinatesTransformation(currentX, currentY, randomTransformation);
            currentX = newCoordinates[0];
            currentY = newCoordinates[1];

            int[] affineColor = config.affineParams().get(randomTransformation).color();
            currentColor[0] = (currentColor[0] + affineColor[0]) / 2;
            currentColor[1] = (currentColor[1] + affineColor[1]) / 2;
            currentColor[2] = (currentColor[2] + affineColor[2]) / 2;

            if (isInBorders(currentX, currentY)) {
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
//закрепляется за каждым аффинным его единственное нелинейное преобразование
    //но правильно чтобы применялись сразу все нелинейные преобразования для данного афинного преобразования

    //TODO закон деметры
    private double[] applyCoordinatesTransformation(double x, double y, int randomTransformation) {

        AffineParam selectedAffineTransformation = config.affineParams().get(randomTransformation);
        Functions function = config.functions().get(randomTransformation);

        double[] newCoordinates = applyAffineTransformation(x, y, selectedAffineTransformation.params());
        x = newCoordinates[0];
        y = newCoordinates[1];


        Double[] nonLinearTransformations = applyNonLinearTransformations(x, y, function);
        x += nonLinearTransformations[0];
        y += nonLinearTransformations[1];

        return new double[]{x, y};
    }

    private int[] convertingCoordinatesToPixelCoordinate(double x, double y) {
        double scale_x = config.width() / (MAX_X - MIN_X);
        double scale_y = config.height() / (MAX_Y - MIN_Y);

        int pixelX = (int) ((x - MIN_X) * scale_x);
        int pixelY = config.height() - 1 - (int) ((y - MIN_Y) * scale_y);

        return new int[]{pixelX, pixelY};
    }


    private int selectAffineTransformation(Random random, ArrayList<AffineParam> params) {
        return random.nextInt(params.size());
    }

    private Double[] applyNonLinearTransformations(double x, double y, Functions function) {
        Double[] coordinates = function.apply(x, y);
        coordinates[0] *= function.getWeight();
        coordinates[1] *= function.getWeight();

        return coordinates;
    }

    private double[] applyAffineTransformation(double x, double y, double[] affineTransformation) {
        double newX = affineTransformation[0] * x
            + affineTransformation[1] * y
            + affineTransformation[2];

        double newY = affineTransformation[3] * x
            + affineTransformation[4] * y
            + affineTransformation[5];

        return new double[]{newX, newY};
    }
}
