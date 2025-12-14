package academy.parsers;

import academy.commandlinearguments.ConfigArguments;
import academy.dto.Config;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

public class ConfigParser {
    public static Config parseCliConfig(ConfigArguments arguments) {
        return new Config(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            PathParser.parsePath(arguments.getOutputPath()).orElseThrow(),
            arguments.getCountOfThreads(),
            AffineParser.parseAffineParam(arguments.getAffineParams()),
            FunctionParser.parseFunctions(arguments.getFunctions())
        );
    }

    public static Config parseJsonConfig(String jsonString) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonString, Config.class);
        } catch (JsonProcessingException exception) {
            //логирование
            throw new IllegalArgumentException();
        }
    }
}
