package academy.parsers;

import academy.dto.Functions;
import java.util.ArrayList;

public class FunctionParser {
    private static final String FUNCTIONS_SEPARATOR = ",";
    private static final String SEPARATOR_FUNCTION_NAME_AND_WEIGHT = ":";
    private static final int FUNCTION_NAME_INDEX = 0;
    private static final int FUNCTION_WEIGHT_INDEX = 1;

    public static ArrayList<Functions> parseFunctions(String functions) {
        ArrayList<Functions> validFunctions = new ArrayList<>();

        try {
            for (String function : functions.split(FUNCTIONS_SEPARATOR)) {
                String[] splitFunction = function.split(SEPARATOR_FUNCTION_NAME_AND_WEIGHT);
                Functions parsedFunction = parseFunctionWithSplittingFunction(splitFunction);

                validFunctions.add(parsedFunction);
            }

            return validFunctions;
        } catch (Exception exception) {
            //логирование
            throw new IllegalArgumentException();
        }
    }

    private static Functions parseFunctionWithSplittingFunction(String[] splitFunction) {
        Functions function = Functions.valueOf(splitFunction[FUNCTION_NAME_INDEX].toUpperCase());
        double weight = Double.parseDouble(splitFunction[FUNCTION_WEIGHT_INDEX]);
        function.setWeight(weight);

        return function;
    }

}
