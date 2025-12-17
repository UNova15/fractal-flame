package academy;

import academy.dto.AffineFunction;
import academy.functions.NonLinearFunction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FractalFunctionCreator {

    public static List<FractalFunction> createFractalFunctions(List<AffineFunction> affineFunctions,
                                                               Map<NonLinearFunctionTypes, Double> nonLinearFunctions) {
        ArrayList<FractalFunction> fractalFunctions = new ArrayList<>();

        for (AffineFunction affineFunction : affineFunctions) {
            FractalFunction fractalFunction = createFractalFunction(affineFunction, nonLinearFunctions);
            fractalFunctions.add(fractalFunction);
        }

        return fractalFunctions;
    }

    private static FractalFunction createFractalFunction(AffineFunction affineFunction,
                                                         Map<NonLinearFunctionTypes, Double> nonLinearFunctions) {
        HashMap<NonLinearFunction, Double> createdNonLinearFunctions = new HashMap<>();

        for (NonLinearFunctionTypes type : nonLinearFunctions.keySet()) {
            double weight = nonLinearFunctions.get(type);
            NonLinearFunction nonLinearFunction = NonLinearFunctionCreator.createNonLinearFunction(type, affineFunction);

            createdNonLinearFunctions.put(nonLinearFunction, weight);
        }

        return new FractalFunction(affineFunction, createdNonLinearFunctions);
    }
}
