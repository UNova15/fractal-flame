package academy.functions.nonlinear;

import academy.functions.NonLinearFunction;

public record LinearFunction() implements NonLinearFunction {

    @Override
    public Double[] apply(double x, double y) {
        return new Double[]{x, y};
    }
}
