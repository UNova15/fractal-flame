package academy.functions.nonlinear;

import academy.functions.FunctionUtils;
import academy.functions.NonLinearFunction;

public record Horseshoe() implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        double totalMultiplier = 1 / FunctionUtils.calculateDistance(x, y);

        double newX = totalMultiplier * (x - y) * (x + y);
        double newY = totalMultiplier * (2 * x * y);

        return new Double[]{newX, newY};
    }

}
