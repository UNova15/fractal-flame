package academy.fractalgenerator;

import academy.dto.configs.AppConfig;
import academy.dto.Image;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FractalGeneratorService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FractalGeneratorService.class);

    public Image generate(AppConfig config) {
        Image image = new Image(config.height(), config.width());

        try (ExecutorService executorService = Executors.newFixedThreadPool(config.countOfThreads())) {
            List<FractalFlameGenerator> generators = FractalGeneratorFactory.createFromConfig(config, image);

            CountDownLatch latch = new CountDownLatch(generators.size());

            for (FractalFlameGenerator generator : generators) {
                executorService.submit(() -> {
                        try {
                            generator.run();
                        } catch (Exception exception) {
                            LOGGER.error("Ошибка работы потока");
                        } finally {
                            latch.countDown();
                        }
                    }
                );
            }

            try {
                latch.await();
            } catch (InterruptedException exception) {
                LOGGER.error("Ошибка создания изображения");
            }
        }

        return image;
    }
}

