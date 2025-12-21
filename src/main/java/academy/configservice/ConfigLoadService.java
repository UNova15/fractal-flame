package academy.configservice;

import academy.commandlinearguments.CommandLineArgs;
import academy.dto.configs.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static academy.validators.ArgumentsValidator.*;

public class ConfigLoadService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigLoadService.class);

    private final CommandLineArgs arguments;
    private final ConfigLoader loadService;

    public ConfigLoadService(CommandLineArgs arguments, ConfigLoader loadService) {
        this.arguments = arguments;
        this.loadService = loadService;
    }

    public AppConfig load() {
        if (arguments.getConfigPath() == null && arguments.getConfig() == null) {
            LOGGER.info("Аргументы командной строки не обнаружены, чтения стандартной конфигурации");
            //загрузка дефол конфига
            throw new IllegalArgumentException();
        }

        if (!isValidArguments(arguments.getConfig()) && !isValidConfigPath(arguments.getConfigPath())) {
            throw new IllegalArgumentException("Некорректные  аргументы командной строки");
        }

        if (arguments.configIsPresent()) {
            LOGGER.info("Чтение параметров из командной строки");
            return loadService.readCliConfig(arguments.getConfig());
        } else {
            LOGGER.info("Чтение параметров JSON файла");
            return loadService.readJsonConfig(arguments.getConfigPath());
        }
    }
}
