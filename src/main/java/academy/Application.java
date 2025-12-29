package academy;

import academy.commandlinearguments.CommandLineArgs;
import academy.configservice.ConfigLoadService;
import academy.configservice.ConfigLoader;
import academy.dto.Image;
import academy.dto.configs.AppConfig;
import academy.fractalgenerator.FractalGeneratorService;
import academy.fractalgenerator.utils.ConfigPreprocessor;
import academy.saver.LocalSaver;
import academy.saver.Saver;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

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

        ConfigPreprocessor preprocessor = new ConfigPreprocessor(config);
        preprocessor.normalizationProbabilities();

        FractalGeneratorService generator = new FractalGeneratorService(config);
        Image picture = generator.generate();

        Saver saver = new LocalSaver(config);
        saver.save(picture);
    }
}
