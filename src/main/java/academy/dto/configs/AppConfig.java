package academy.dto.configs;

import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.nio.file.Path;
import java.util.List;

public record AppConfig(int height, int width, long seed, int iterationsCount, int countOfThreads, Path outputPat,
                        List<AffineFunction> affineFunctions, List<AbstractFunction> nonLinearFunctions) {
}
