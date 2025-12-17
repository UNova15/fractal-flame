package academy;

import java.util.Map;

public class ProbabilityNormalizer {

    public static void normalizationProbabilitiesNonLinearFunctions(Map<NonLinearFunctionTypes, Double> functions) {
        double sumProbabilities = functions.values().stream().mapToDouble(Double::doubleValue).sum();

        for (NonLinearFunctionTypes function : functions.keySet()) {
            double probability = functions.get(function) / sumProbabilities;
            functions.put(function, probability);
        }
    }

}

