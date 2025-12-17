package academy.functions.nonlinear;

import academy.functions.NonLinearFunction;

public record Sinusoidal() implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        double newX = Math.sin(x);
        double newY = Math.sin(y);

        return new Double[]{newX, newY};
    }
}
