package academy;

import academy.commandlinearguments.CommandLineArgs;
import academy.configservice.ConfigLoader;
import academy.configservice.ConfigLoadService;
import academy.dto.Config;
import academy.dto.Image;
import academy.fractalgenerator.FractalFlameGenerator;
import academy.fractalgenerator.postprocessing.ColorHandler;
import academy.fractalgenerator.utils.FractalComponentSelector;
import academy.fractalgenerator.utils.ProbabilityNormalizer;
import academy.saver.Saver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

//TODO починить валидацию
//TODO добавить многопоточность
//TODO сделать чтение из JSON
//TODO проверка требований тз, проверка кода, рефакто
//TODO тесты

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
        ConfigLoadService loadService = new ConfigLoadService(arguments, new ConfigLoader());
        Config config = loadService.load();

        ProbabilityNormalizer.normalizationProbabilities(config.nonLinearFunctions());

        FractalFlameGenerator generator = new FractalFlameGenerator(config,
            new Image(config.height(), config.width()),
            new FractalComponentSelector(config.seed()),
            new Palette()
        );

        Image picture = generator.generate();

        ColorHandler handler = new ColorHandler();
        handler.handle(picture);

        Saver saver = new Saver();
        saver.save("XDDD.png", picture, config.width(), config.height());

    }
}
