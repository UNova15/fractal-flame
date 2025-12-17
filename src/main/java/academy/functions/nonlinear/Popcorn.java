package academy.functions.nonlinear;

import academy.functions.NonLinearFunction;

import static java.lang.Math.*;

public record Popcorn(double c,double f) implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        double newX = x + c * sin(tan(3 * y));
        double newY = y + f * sin(tan(3 * x));

        return new Double[]{newX, newY};
    }
}
