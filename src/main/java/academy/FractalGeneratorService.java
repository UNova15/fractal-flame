package academy;

import academy.dto.AppConfig;
import academy.dto.Image;
import academy.fractalgenerator.FractalFlameGenerator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FractalGeneratorService {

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
                            //логгирование
                        } finally {
                            latch.countDown();
                        }
                    }
                );
            }

            try {
                latch.await();
            } catch (InterruptedException exception) {
                //логгирование
            }
        }

        return image;
    }
}

