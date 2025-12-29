package academy.configservice;

import academy.argumentsparsers.AffineFunctionParser;
import academy.argumentsparsers.NonLinearFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.cliconfig.CliConfigParser;
import academy.configservice.parsers.cliconfig.NonLinearFunctionCreator;
import academy.configservice.parsers.jsonconfig.JsonConfigParser;
import academy.configservice.parsers.jsonconfig.JsonConfigToAppConfigParser;
import academy.configservice.parsers.jsonconfig.JsonReader;
import academy.dto.configs.AppConfig;

public class ConfigLoader {

    public AppConfig readJsonConfig(String configPath) {
        JsonReader reader = new JsonReader(configPath);
        String jsonConfig = reader.read();
        JsonConfigParser parser = new JsonConfigParser(jsonConfig, new JsonConfigToAppConfigParser());

        return parser.parse();
    }

    public AppConfig readCliConfig(ConfigArguments arguments) {
        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        NonLinearFunctionCreator nonLinearCreator = new NonLinearFunctionCreator(parser);
        AffineFunctionParser affineCreator = new AffineFunctionParser();

        CliConfigParser CliParser = new CliConfigParser(arguments, affineCreator, nonLinearCreator);
        return CliParser.parse();
    }
}
