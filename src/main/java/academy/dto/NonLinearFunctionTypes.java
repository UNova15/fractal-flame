package academy.dto;

import academy.functions.nonlinearfunctions.*;
import java.util.function.Function;

public enum NonLinearFunctionTypes {
    LINEAR(LinearFunction::new),
    SINUSOIDAL(Sinusoidal::new),
    SPHERICAL(Spherical::new),
    SWIRL(Swirl::new),
    HORSESHOE(Horseshoe::new),
    POPCORN(Popcorn::new);

    private final Function<Double, AbstractFunction> creator;

    NonLinearFunctionTypes(Function<Double, AbstractFunction> creator) {
        this.creator = creator;
    }

    public AbstractFunction create(double weight) {
        return creator.apply(weight);
    }
}
