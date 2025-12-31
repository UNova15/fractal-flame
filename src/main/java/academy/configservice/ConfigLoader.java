package academy.configservice;

import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.cliconfig.AffineFunctionParser;
import academy.configservice.parsers.cliconfig.CliConfigParser;
import academy.configservice.parsers.cliconfig.NonLinearFunctionCreator;
import academy.configservice.parsers.cliconfig.NonLinearFunctionParser;
import academy.configservice.parsers.jsonconfig.JsonConfigParser;
import academy.configservice.parsers.jsonconfig.JsonConfigToAppConfigParser;
import academy.configservice.parsers.jsonconfig.JsonReader;
import academy.dto.configs.AppConfig;

public class ConfigLoader {

    public AppConfig loadJsonConfig(String configPath) {
        JsonReader reader = new JsonReader(configPath);
        String jsonConfig = reader.read();
        JsonConfigParser parser = new JsonConfigParser(jsonConfig, new JsonConfigToAppConfigParser());

        return parser.parse();
    }

    public AppConfig loadCliConfig(ConfigArguments arguments) {
        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        NonLinearFunctionCreator nonLinearCreator = new NonLinearFunctionCreator(parser);
        AffineFunctionParser affineCreator = new AffineFunctionParser();

        CliConfigParser CliParser = new CliConfigParser(arguments, affineCreator, nonLinearCreator);
        return CliParser.parse();
    }
}
