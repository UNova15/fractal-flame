package academy.dto;

import java.nio.file.Path;
import java.util.ArrayList;

public record Config(int height, int width, long seed, int iterationsCount, Path outputPath, int countOfThreads,
                     ArrayList<AffineParam> affineParams, ArrayList<Functions> functions) {
}
