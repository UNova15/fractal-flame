package academy.functions.nonlinearfunctions;

import java.util.Map;

public interface NonLinearFunction {
    Double[] apply(double coordinateX, double coordinateY, Map<String, Double> functionArgs);
}
