package academy.dto.configs.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class JsonConfig {
    private Size size;
    private int threads;
    private long seed;
    private List<NonLinearJsonFunction> functions;

    @JsonProperty("iteration_count")
    private int iterationCount;

    @JsonProperty("output_path")
    private String outputPath;

    @JsonProperty("affine_params")
    private List<AffineFunctionJson> affineParams;

    @JsonProperty("gamma")
    private double valueOfGamma;

    @JsonProperty("gamma_correction")
    private boolean isGammaCorrectionEnabled;

    @JsonProperty("symmetry_level")
    private int symmetryLevel;

    public int getSymmetryLevel() {
        return symmetryLevel;
    }

    public void setSymmetryLevel(int symmetryLevel) {
        this.symmetryLevel = symmetryLevel;
    }

    public double getValueOfGamma() {
        return valueOfGamma;
    }

    public boolean isGammaCorrectionEnabled() {
        return isGammaCorrectionEnabled;
    }

    public void setValueOfGamma(double valueOfGamma) {
        this.valueOfGamma = valueOfGamma;
    }

    public void setGammaCorrectionFlag(boolean gammaCorrectionEnabled) {
        isGammaCorrectionEnabled = gammaCorrectionEnabled;
    }

    public void setIterationCount(int iterationCount) {
        this.iterationCount = iterationCount;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    public void setThreads(int threads) {
        this.threads = threads;
    }

    public void setSeed(long seed) {
        this.seed = seed;
    }

    public void setFunctions(List<NonLinearJsonFunction> functions) {
        this.functions = functions;
    }

    public void setAffineParams(List<AffineFunctionJson> affineParams) {
        this.affineParams = affineParams;
    }

    public int getHeight() {
        return size.getHeight();
    }

    public int getWidth() {
        return size.getWidth();
    }

    public int getIterationCount() {
        return iterationCount;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public int getThreads() {
        return threads;
    }

    public long getSeed() {
        return seed;
    }

    public List<NonLinearJsonFunction> getFunctions() {
        return functions;
    }

    public List<AffineFunctionJson> getAffineParams() {
        return affineParams;
    }
}
