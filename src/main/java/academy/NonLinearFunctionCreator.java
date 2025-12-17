package academy;

import academy.dto.AffineFunction;
import academy.functions.NonLinearFunction;
import academy.functions.nonlinear.Horseshoe;
import academy.functions.nonlinear.LinearFunction;
import academy.functions.nonlinear.Popcorn;
import academy.functions.nonlinear.Sinusoidal;
import academy.functions.nonlinear.Spherical;
import academy.functions.nonlinear.Swirl;

public class NonLinearFunctionCreator {
    public static NonLinearFunction createNonLinearFunction(NonLinearFunctionTypes type, AffineFunction affineFunction) {
        return switch (type) {
            case LINEAR -> new LinearFunction();
            case SINUSOIDAL -> new Sinusoidal();
            case SPHERICAL -> new Spherical();
            case SWIRL -> new Swirl();
            case HORSESHOE -> new Horseshoe();
            case POPCORN -> new Popcorn(affineFunction.getParam("c"), affineFunction.getParam("f"));
        };
    }
}
