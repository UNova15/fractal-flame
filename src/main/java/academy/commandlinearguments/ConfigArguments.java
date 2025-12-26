package academy.commandlinearguments;

import picocli.CommandLine.Option;

public class ConfigArguments {

    @Option(
            names = {"-w", "--width"},
            description = "Screen width",
            required = true)
    private int width;

    @Option(
            names = {"-h", "--height"},
            description = "Screen height",
            required = true)
    private int height;

    @Option(
            names = {"--seed"},
            description = "Generation seed",
            required = true)
    private long seed;

    @Option(
            names = {"-i", "--iteration-count"},
            description = "Number of iterations when rendering an image",
            required = true)
    private int iterationCount;

    @Option(
            names = {"-o", "--output-path"},
            description = "Path to the saved file",
            required = true)
    private String outputPath;

    @Option(
            names = {"-t", "--threads"},
            description = "Number of processing threads",
            required = true)
    private int countOfThreads;

    @Option(
            names = {"-ap", "--affine-params"},
            description = "Configuration of affine transformations",
            required = true)
    private String affineParams;

    @Option(
            names = {"-f", "--functions"},
            description = "Configuration of transformation methods",
            required = true)
    private String functions;

    @Option(
            names = {"-g", "--gamma-correction"},
            description = "Enabled gamma correction",
            required = false)
    private boolean isGammaCorrectionEnabled;

    @Option(
            names = {"--gamma"},
            description = "Value of gamma correction",
            required = false)
    private double valueOfGamma;

    @Option(
            names = {"-s", "--symmetry-level"},
            description = "Level of symmetry",
            required = false)
    private int symmetryLevel;

    public int getSymmetryLevel() {
        return symmetryLevel;
    }

    public boolean isGammaCorrectionEnabled() {
        return isGammaCorrectionEnabled;
    }

    public double getValueOfGamma() {
        return valueOfGamma;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public long getSeed() {
        return seed;
    }

    public int getIterationCount() {
        return iterationCount;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public int getCountOfThreads() {
        return countOfThreads;
    }

    public String getAffineParams() {
        return affineParams;
    }

    public String getFunctions() {
        return functions;
    }
}
