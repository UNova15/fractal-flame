package academy.dto;

import java.util.Map;

public record AffineFunction(Map<String, Double> params, int[] color) {

    public double getParam(String paramName) {
        return params.get(paramName);
    }

}
