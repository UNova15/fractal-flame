package academy;

import academy.dto.NonLinearFunctionTypes;
import academy.dto.configs.AppConfig;
import academy.dto.configs.json.AffineFunctionJson;
import academy.dto.configs.json.JsonConfig;
import academy.dto.configs.json.NonLinearJsonFunction;
import academy.dto.configs.json.Size;
import academy.functions.AffineFunction;
import academy.functions.FunctionUtils;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TestsUtil {
    public static AppConfig createAppConfig(
            int width,
            int height,
            long seed,
            int iterationsCount,
            int countOfThreads,
            Path outputPath,
            boolean isGammaCorrectionEnabled,
            double valueOfGamma,
            int symmetryLevel,
            List<Map<String, Double>> affineFunctions,
            Map<String, Double> nonLinearFunctions) {

        List<AffineFunction> affine = createAffineFunctions(affineFunctions);
        List<AbstractFunction> nonLinear = createNonLinearFunction(nonLinearFunctions);

        return new AppConfig(
                height,
                width,
                seed,
                iterationsCount,
                countOfThreads,
                outputPath,
                affine,
                nonLinear,
                isGammaCorrectionEnabled,
                valueOfGamma,
                symmetryLevel);
    }

    public static JsonConfig createTestJsonConfig(
            List<Map<String, Double>> affineFunctions,
            Map<String, Double> functions,
            int iterationsCount,
            long seed,
            int width,
            int height,
            int countOfThreads,
            String outputPath,
            int symmetryLevel,
            boolean isGammaCorrectionEnabled,
            double valueOfGamma) {
        JsonConfig jsonConfig = new JsonConfig();
        List<NonLinearJsonFunction> jsonNonLinearFunctions = createJsonNonLinearFunction(functions);
        List<AffineFunctionJson> jsonAffineFunctions = createJsonAffineFunction(affineFunctions);

        Size size = new Size();
        size.setWidth(width);
        size.setHeight(height);

        jsonConfig.setAffineParams(jsonAffineFunctions);
        jsonConfig.setFunctions(jsonNonLinearFunctions);
        jsonConfig.setIterationCount(iterationsCount);
        jsonConfig.setSeed(seed);
        jsonConfig.setSize(size);
        jsonConfig.setThreads(countOfThreads);
        jsonConfig.setOutputPath(outputPath);
        jsonConfig.setSymmetryLevel(symmetryLevel);
        jsonConfig.setGammaCorrectionFlag(isGammaCorrectionEnabled);
        jsonConfig.setValueOfGamma(valueOfGamma);
        return jsonConfig;
    }

    public static List<AffineFunction> createAffineFunctions(List<Map<String, Double>> affineFunctions) {
        ArrayList<AffineFunction> parsedFunctions = new ArrayList<>();

        for (Map<String, Double> function : affineFunctions) {
            double color = FunctionUtils.generateColorWithParams(function);
            parsedFunctions.add(new AffineFunction(function, color));
        }
        return parsedFunctions;
    }

    public static List<AbstractFunction> createNonLinearFunction(Map<String, Double> nonLinearFunctions) {
        ArrayList<AbstractFunction> parsedNonLinearFunctions = new ArrayList<>();

        for (Map.Entry<String, Double> function : nonLinearFunctions.entrySet()) {
            String name = function.getKey();
            double weight = function.getValue();
            AbstractFunction nonLinear =
                    NonLinearFunctionTypes.valueOf(name.toUpperCase()).create(weight);
            parsedNonLinearFunctions.add(nonLinear);
        }
        return parsedNonLinearFunctions;
    }

    public static List<NonLinearJsonFunction> createJsonNonLinearFunction(Map<String, Double> functions) {

        ArrayList<NonLinearJsonFunction> jsonFunctions = new ArrayList<>();
        for (Map.Entry<String, Double> function : functions.entrySet()) {
            NonLinearJsonFunction parsedFunction = new NonLinearJsonFunction();
            parsedFunction.setName(function.getKey());
            parsedFunction.setWeight(function.getValue());
            jsonFunctions.add(parsedFunction);
        }
        return jsonFunctions;
    }

    public static List<AffineFunctionJson> createJsonAffineFunction(List<Map<String, Double>> functions) {
        ArrayList<AffineFunctionJson> parsedFunction = new ArrayList<>();

        for (Map<String, Double> function : functions) {
            AffineFunctionJson affineFunctionJson = new AffineFunctionJson();
            affineFunctionJson.setA(function.get("a"));
            affineFunctionJson.setB(function.get("b"));
            affineFunctionJson.setC(function.get("c"));
            affineFunctionJson.setD(function.get("d"));
            affineFunctionJson.setE(function.get("e"));
            affineFunctionJson.setF(function.get("f"));

            parsedFunction.add(affineFunctionJson);
        }
        return parsedFunction;
    }
}
