package academy.configservice.parsers.cliconfig;

import academy.argumentsparsers.NonLinearFunctionParser;
import academy.dto.NonLinearFunctionTypes;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NonLinearFunctionCreator {
    private final NonLinearFunctionParser parser;

    public NonLinearFunctionCreator(NonLinearFunctionParser parser) {
        this.parser = parser;
    }

    public List<AbstractFunction> createNonLinearFunctionList(String functions) {
        Map<NonLinearFunctionTypes, Double> parsedFunctions = parser.parseNonLinearFunction(functions);
        List<AbstractFunction> createdFunctions = new ArrayList<>();

        for (Map.Entry<NonLinearFunctionTypes, Double> function : parsedFunctions.entrySet()) {
            AbstractFunction newFunction = createNonLinearFunction(function.getKey(), function.getValue());
            createdFunctions.add(newFunction);
        }
        return createdFunctions;
    }

    private AbstractFunction createNonLinearFunction(NonLinearFunctionTypes type, double weight) {
        return type.create(weight);
    }
}
