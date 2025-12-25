package academy;

import academy.commandlinearguments.CommandLineArgs;
import academy.configservice.ConfigLoader;
import academy.configservice.ConfigLoadService;
import academy.dto.configs.AppConfig;
import academy.dto.Image;
import academy.fractalgenerator.FractalGeneratorService;
import academy.fractalgenerator.utils.ProbabilityNormalizer;
import academy.saver.LocalSaver;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

//TODO проверка требований тз, проверка кода, рефактор
//TODO добавить поддержку симметрии
//TODO тесты

@Command(name = "Fractal flame application", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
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

        FractalGeneratorService generator = new FractalGeneratorService(config);
        Image picture = generator.generate();

        LocalSaver saver = new LocalSaver(config);
        saver.save(picture);
    }
}
