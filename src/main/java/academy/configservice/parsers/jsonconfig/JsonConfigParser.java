package academy.configservice.parsers.jsonconfig;

import academy.configservice.parsers.ConfigParser;
import academy.dto.NonLinearFunctionTypes;
import academy.dto.configs.AppConfig;
import academy.dto.configs.json.AffineFunctionJson;
import academy.dto.configs.json.JsonConfig;
import academy.dto.configs.json.NonLinearJsonFunction;
import academy.functions.AffineFunction;
import academy.functions.FunctionUtils;
import academy.functions.nonlinearfunctions.AbstractFunction;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// TODO вынести в отдельный класс парсинг JsonConfig - AppConfig
public class JsonConfigParser implements ConfigParser {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonConfigParser.class);

    private String jsonConfig;

    public JsonConfigParser(String jsonConfig) {
        this.jsonConfig = jsonConfig;
    }

    @Override
    public AppConfig parse() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonConfig config = mapper.readValue(jsonConfig, JsonConfig.class);
            return parseJsonConfigToAppConfig(config);
        } catch (JsonProcessingException exception) {
            LOGGER.error("Ошибка парсинга JSON {}", jsonConfig);
            throw new IllegalArgumentException();
        }
    }

    private AppConfig parseJsonConfigToAppConfig(JsonConfig jsonConfig) {
        int height = jsonConfig.getHeight();
        int width = jsonConfig.getWidth();
        int countOfThreads = jsonConfig.getThreads();
        int iterationsCount = jsonConfig.getIterationCount();
        long seed = jsonConfig.getSeed();
        boolean isGammaCorrectionEnabled = jsonConfig.isGammaCorrectionEnabled();
        double valueOfGamma = jsonConfig.getValueOfGamma();
        int symmetryLevel = jsonConfig.getSymmetryLevel();
        Path outputPath = Path.of(jsonConfig.getOutputPath());

        List<AbstractFunction> nonLinear = jsonConfig.getFunctions().stream()
                .map(this::parseNonLinearJsonFunctionToNonLinear)
                .toList();

        List<AffineFunction> affine = jsonConfig.getAffineParams().stream()
                .map(this::parseAffineJsonFunctionToAffine)
                .toList();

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
