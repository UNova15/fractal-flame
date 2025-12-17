package academy.functions.nonlinear;

import academy.functions.FunctionUtils;
import academy.functions.NonLinearFunction;

public record Spherical() implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        double r = FunctionUtils.calculateDistance(x, y);
        double totalMultiplier = 1 / (r * r);

        double newX = totalMultiplier * x;
        double newY = totalMultiplier * y;

        return new Double[]{newX, newY};
    }


}
