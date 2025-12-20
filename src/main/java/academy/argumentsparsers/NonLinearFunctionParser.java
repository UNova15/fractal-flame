package academy.argumentsparsers;

import academy.dto.NonLinearFunctionTypes;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class NonLinearFunctionParser {
    private static final String FUNCTIONS_SEPARATOR = ",";
    private static final String SEPARATOR_FUNCTION_NAME_AND_WEIGHT = ":";
    private static final int FUNCTION_NAME_INDEX = 0;
    private static final int FUNCTION_WEIGHT_INDEX = 1;

    public  Map<NonLinearFunctionTypes, Double> parseNonLinearFunction(String functions) {
        Map<NonLinearFunctionTypes, Double> validFunctions = new HashMap<>();

        try {
            for (String function : functions.split(FUNCTIONS_SEPARATOR)) {
                String[] splitFunction = function.split(SEPARATOR_FUNCTION_NAME_AND_WEIGHT);

                Optional<NonLinearFunctionTypes> functionType = parseNonLinearType(splitFunction[FUNCTION_NAME_INDEX]);
                Optional<Double> functionWeight = parseWeight(splitFunction[FUNCTION_WEIGHT_INDEX]);

                if (functionType.isPresent() && functionWeight.isPresent()) {
                    validFunctions.put(functionType.get(), functionWeight.get());
                }
            }

            return validFunctions;
        } catch (Exception exception) {
            //логирование
            throw new IllegalArgumentException();
        }
    }

    private  Optional<NonLinearFunctionTypes> parseNonLinearType(String name) {
        try {
            NonLinearFunctionTypes functionType = NonLinearFunctionTypes.valueOf(name.toUpperCase());
            return Optional.of(functionType);
        } catch (IllegalArgumentException exception) {
            //логирование
            return Optional.empty();
        }
    }

    private  Optional<Double> parseWeight(String weight) {
        try {
            double parsedWeight = Double.parseDouble(weight);
            return Optional.of(parsedWeight);
        } catch (IllegalArgumentException exception) {
            //логирование
            return Optional.empty();
        }
    }
}
