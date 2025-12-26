package academy.fractalgenerator;

import academy.dto.Image;
import academy.dto.configs.AppConfig;
import academy.dto.configs.FractalGeneratorConfig;
import academy.fractalgenerator.utils.FractalComponentSelector;
import academy.fractalgenerator.utils.Palette;
import academy.fractalgenerator.utils.SymmetryHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;

public class FractalGeneratorFactory {
    public static List<FractalFlameGenerator> createFromConfig(AppConfig appConfig, Image image) {
        ArrayList<FractalFlameGenerator> generators = new ArrayList<>();
        SplittableRandom random = new SplittableRandom(appConfig.seed());

        for (int i = 0; i < appConfig.countOfThreads(); i++) {
            FractalGeneratorConfig generatorConfig = createGeneratorConfig(appConfig, image, random.split());
            FractalFlameGenerator generator = new FractalFlameGenerator(generatorConfig);
            generators.add(generator);
        }
        return generators;
    }

    private static FractalGeneratorConfig createGeneratorConfig(
            AppConfig appConfig, Image image, SplittableRandom random) {
        int countOfIterationsInThreads = appConfig.iterationsCount() / appConfig.countOfThreads();
        FractalComponentSelector selector = new FractalComponentSelector(random);
        Palette palette = new Palette();
        SymmetryHandler symmetryHandler = new SymmetryHandler(appConfig.symmetryLevel());

        return new FractalGeneratorConfig(
                image,
                selector,
                palette,
                appConfig.affineFunctions(),
                appConfig.nonLinearFunctions(),
                symmetryHandler,
                countOfIterationsInThreads,
                appConfig.width(),
                appConfig.height());
    }
}
