package academy;

import academy.commandlinearguments.CommandLineArgs;
import academy.configservice.ConfigLoadService;
import academy.dto.Config;
import academy.dto.Picture;
import academy.validators.ArgumentsValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

@Command(name = "Fractal flame application", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    @Mixin
    CommandLineArgs arguments;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        Config config;
        ConfigLoadService loadService = new ConfigLoadService();

        if (arguments.configIsPresent() && ArgumentsValidator.isValidConfig(arguments.getConfig())) {
            config = loadService.readCliConfig(arguments.getConfig());

        } else if (arguments.configPathIsPresent() && ArgumentsValidator.isValidConfigPath(arguments.getConfigPath())) {
            config = loadService.readJsonConfig(arguments.getConfigPath());

        } else {
            throw new IllegalArgumentException("Некорректные  аргументы командной строки");
        }

        FractalFlameGenerator generator = new FractalFlameGenerator(config,new Picture(config.height(),config.width()),new FunctionSelector(config.seed()));
        Picture picture= generator.generate();

        ColorHandler handler = new ColorHandler();
        handler.handle(picture);

        Saver saver = new Saver();
        saver.save("XDDD.png",picture, config.width(), config.height());

    }
}
