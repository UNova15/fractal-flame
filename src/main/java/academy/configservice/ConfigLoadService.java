package academy.configservice;

import static academy.validators.ArgumentsValidator.*;

import academy.commandlinearguments.CommandLineArgs;
import academy.dto.configs.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigLoadService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigLoadService.class);
    private static final String DEFAULT_PATH = "src/main/resources/config.json";

    private final CommandLineArgs arguments;
    private final ConfigLoader loader;

    public ConfigLoadService(CommandLineArgs arguments, ConfigLoader loadService) {
        this.arguments = arguments;
        this.loader = loadService;
    }

    public AppConfig load() {
        AppConfig config;

        if (!arguments.areParametersPassed()) {
            LOGGER.info("Аргументы командной строки не обнаружены, чтения стандартной конфигурации");
            return loader.readJsonConfig(DEFAULT_PATH);
        }

        if (!isValidArguments(arguments.getConfig()) && !isValidConfigPath(arguments.getConfigPath())) {
            throw new IllegalArgumentException("Некорректные  аргументы командной строки");
        }

        if (arguments.configIsPresent()) {
            LOGGER.info("Чтение параметров из командной строки");
            config = loader.readCliConfig(arguments.getConfig());
        } else {
            LOGGER.info("Чтение параметров JSON файла");
            config = loader.readJsonConfig(arguments.getConfigPath());
        }

        LOGGER.info("конфиг загружен успешно {}", config);
        return config;
    }
}
