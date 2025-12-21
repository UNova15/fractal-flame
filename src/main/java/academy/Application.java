package academy;

import academy.commandlinearguments.CommandLineArgs;
import academy.configservice.ConfigLoader;
import academy.configservice.ConfigLoadService;
import academy.dto.AppConfig;
import academy.dto.Image;
import academy.fractalgenerator.FractalGeneratorService;
import academy.fractalgenerator.postprocessing.ColorHandler;
import academy.fractalgenerator.utils.ProbabilityNormalizer;
import academy.saver.LocalSaver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

//TODO добавить логгирование
//TODO сделать чтение из JSON
//TODO проверка требований тз, проверка кода, рефактор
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
        AppConfig config = loadService.load();

        ProbabilityNormalizer.normalizationProbabilities(config.nonLinearFunctions());

        FractalGeneratorService generator = new FractalGeneratorService();

        Image picture = generator.generate(config);

        ColorHandler handler = new ColorHandler();
        handler.handle(picture);

        LocalSaver saver = new LocalSaver();
        saver.save("Test.png", picture);
    }
}
