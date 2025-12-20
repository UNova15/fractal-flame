package academy.dto;

import academy.functions.nonlinearfunctions.AbstractFunction;
import academy.functions.nonlinearfunctions.Horseshoe;
import academy.functions.nonlinearfunctions.LinearFunction;
import academy.functions.nonlinearfunctions.Popcorn;
import academy.functions.nonlinearfunctions.Sinusoidal;
import academy.functions.nonlinearfunctions.Spherical;
import academy.functions.nonlinearfunctions.Swirl;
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
