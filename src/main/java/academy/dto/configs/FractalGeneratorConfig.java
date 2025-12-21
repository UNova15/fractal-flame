package academy.dto.configs;

import academy.dto.Image;
import academy.fractalgenerator.utils.Palette;
import academy.fractalgenerator.utils.FractalComponentSelector;
import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.List;

public record FractalGeneratorConfig(Image picture, FractalComponentSelector selector, Palette palette,
                                     List<AffineFunction> affineFunctions, List<AbstractFunction> nonLinearFunctions,
                                     int iterationsCount, int width, int height) {
}
