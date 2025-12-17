package academy.dto;

import academy.FractalFunction;
import java.nio.file.Path;
import java.util.List;

public record Config(int height, int width, long seed, int iterationsCount, int countOfThreads, Path outputPat,
                     List<FractalFunction> functions) {
}
