package academy.configservice;

import academy.configservice.parsers.cliconfig.NonLinearFunctionCreator;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.cliconfig.CliConfigParser;
import academy.configservice.parsers.jsonconfig.JsonConfigParser;
import academy.configservice.parsers.jsonconfig.JsonReader;
import academy.dto.configs.AppConfig;
import academy.argumentsparsers.AffineFunctionParser;
import academy.argumentsparsers.NonLinearFunctionParser;

public class ConfigLoader {

    public AppConfig readJsonConfig(String configPath) {
        JsonReader reader = new JsonReader(configPath);
        String jsonConfig = reader.read();
        JsonConfigParser parser = new JsonConfigParser(jsonConfig);

        return parser.parse();
    }

    public AppConfig readCliConfig(ConfigArguments arguments) {
        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        NonLinearFunctionCreator nonLinearCreator = new NonLinearFunctionCreator(parser);
        AffineFunctionParser affineCreator = new AffineFunctionParser();

        CliConfigParser CliParser = new CliConfigParser(arguments,affineCreator,nonLinearCreator);
        return CliParser.parse();
    }

}
