package academy.functions.nonlinear;

import academy.functions.FunctionUtils;
import academy.functions.NonLinearFunction;

import static java.lang.Math.*;

public record Swirl() implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        double r = FunctionUtils.calculateDistance(x, y);

        double newX = x * sin(r * r) - y * cos(r * r);
        double newY = x * cos(r * r) + y * sin(r * r);

        return new Double[]{newX, newY};
    }
}
