package academy.configservice;

import academy.commandlinearguments.CommandLineArgs;
import academy.dto.AppConfig;

public class ConfigLoadService {
    private final CommandLineArgs arguments;
    private final ConfigLoader loadService;

    public ConfigLoadService(CommandLineArgs arguments, ConfigLoader loadService){
        this.arguments = arguments;
        this.loadService = loadService;
    }

    public AppConfig load(){
        if (arguments.configIsPresent()) {
            return loadService.readCliConfig(arguments.getConfig());

        } else if (arguments.configPathIsPresent()) {
            return loadService.readJsonConfig(arguments.getConfigPath());

        } else {
            //Логирование
            throw new IllegalArgumentException("Некорректные  аргументы командной строки");
        }
    }

}
