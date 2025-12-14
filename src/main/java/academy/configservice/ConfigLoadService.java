package academy.configservice;

import academy.commandlinearguments.ConfigArguments;
import academy.configservice.cliservice.CliConfigParser;
import academy.configservice.jsonconfig.JsonConfigParser;
import academy.configservice.jsonconfig.JsonReader;
import academy.dto.Config;

//осущевствляет и чтение и парсинг

public class ConfigLoadService {

    public Config readJsonConfig(String configPath) {
        JsonReader reader = new JsonReader(configPath);
        String jsonConfig = reader.read();
        JsonConfigParser parser = new JsonConfigParser(jsonConfig);

        return parser.parse();
    }

    public Config readCliConfig(ConfigArguments arguments) {
        CliConfigParser parser = new CliConfigParser(arguments);
        return parser.parse();
    }

}
