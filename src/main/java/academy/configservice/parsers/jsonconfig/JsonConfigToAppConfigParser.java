package academy.configservice.parsers.jsonconfig;

import academy.dto.NonLinearFunctionTypes;
import academy.dto.configs.AppConfig;
import academy.dto.configs.json.AffineFunctionJson;
import academy.dto.configs.json.JsonConfig;
import academy.dto.configs.json.NonLinearJsonFunction;
import academy.functions.AffineFunction;
import academy.functions.FunctionUtils;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class JsonConfigToAppConfigParser {

    public AppConfig parseJsonConfigToAppConfig(JsonConfig jsonConfig) {
        Path outputPath = Path.of(jsonConfig.getOutputPath());

        List<AbstractFunction> nonLinear = jsonConfig.getFunctions().stream()
                .map(this::parseNonLinearJsonFunctionToNonLinear)
                .toList();

        List<AffineFunction> affine = jsonConfig.getAffineParams().stream()
                .map(this::parseAffineJsonFunctionToAffine)
                .toList();

        return new AppConfig(
                jsonConfig.getHeight(),
                jsonConfig.getWidth(),
                jsonConfig.getSeed(),
                jsonConfig.getIterationCount(),
                jsonConfig.getThreads(),
                outputPath,
                affine,
                nonLinear,
                jsonConfig.isGammaCorrectionEnabled(),
                jsonConfig.getValueOfGamma(),
                jsonConfig.getSymmetryLevel());
    }

    private AbstractFunction parseNonLinearJsonFunctionToNonLinear(NonLinearJsonFunction jsonFunction) {
        String name = jsonFunction.getName();
        double weight = jsonFunction.getWeight();
        return NonLinearFunctionTypes.valueOf(name.toUpperCase()).create(weight);
    }

    private AffineFunction parseAffineJsonFunctionToAffine(AffineFunctionJson jsonAffine) {
        Map<String, Double> params = Map.of(
                "a",
                jsonAffine.getA(),
                "b",
                jsonAffine.getB(),
                "c",
                jsonAffine.getC(),
                "d",
                jsonAffine.getD(),
                "e",
                jsonAffine.getE(),
                "f",
                jsonAffine.getF());
        double color = FunctionUtils.generateColorWithParams(params);
        return new AffineFunction(params, color);
    }
}
