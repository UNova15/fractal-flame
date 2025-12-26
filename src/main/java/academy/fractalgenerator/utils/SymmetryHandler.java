package academy.fractalgenerator.utils;

import static java.lang.Math.*;

import java.util.ArrayList;
import java.util.List;

public class SymmetryHandler {
    private final int symmetryLevel;
    private final double angleStep;

    public SymmetryHandler(int symmetryLevel) {
        this.symmetryLevel = (symmetryLevel == 0) ? 1 : symmetryLevel;
        this.angleStep = 2 * PI / this.symmetryLevel;
    }

    public List<double[]> calculateSymmetricalPoints(double x, double y) {
        List<double[]> points = new ArrayList<>();

        for (int i = 0; i < symmetryLevel; i++) {
            double step = i * angleStep;

            double newX = x * cos(step) - y * sin(step);
            double newY = x * sin(step) + y * cos(step);

            points.add(new double[] {newX, newY});
        }
        return points;
    }
}
