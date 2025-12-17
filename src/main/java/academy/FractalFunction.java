package academy;

import academy.dto.AffineFunction;
import academy.functions.NonLinearFunction;
import java.util.Map;

public record FractalFunction(AffineFunction affineFunction, Map<NonLinearFunction,Double> nonLinearFunctions) {
}
