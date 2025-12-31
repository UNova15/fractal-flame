package academy.configservice.parsers.cliconfig;

import academy.dto.NonLinearFunctionTypes;
import java.util.HashMap;
import java.util.Map;

public class NonLinearFunctionParser {
    private static final String FUNCTIONS_SEPARATOR = ",";
    private static final String SEPARATOR_FUNCTION_NAME_AND_WEIGHT = ":";
    private static final int FUNCTION_NAME_INDEX = 0;
    private static final int FUNCTION_WEIGHT_INDEX = 1;

    public Map<NonLinearFunctionTypes, Double> parseFunction(String functions) throws IllegalArgumentException {
        Map<NonLinearFunctionTypes, Double> validFunctions = new HashMap<>();

        for (String function : functions.split(FUNCTIONS_SEPARATOR)) {
            String[] splitFunction = function.split(SEPARATOR_FUNCTION_NAME_AND_WEIGHT);

            NonLinearFunctionTypes functionType = parseNonLinearType(splitFunction[FUNCTION_NAME_INDEX]);
            double functionWeight = parseWeight(splitFunction[FUNCTION_WEIGHT_INDEX]);
            validFunctions.put(functionType, functionWeight);
        }

        return validFunctions;
    }

    private NonLinearFunctionTypes parseNonLinearType(String name) {
        return NonLinearFunctionTypes.valueOf(name.toUpperCase());
    }

    private double parseWeight(String weight) {
        return Double.parseDouble(weight);
    }
}
