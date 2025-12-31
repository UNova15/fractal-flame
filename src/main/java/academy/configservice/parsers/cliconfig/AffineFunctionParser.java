package academy.configservice.parsers.cliconfig;

import academy.functions.AffineFunction;
import academy.functions.FunctionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AffineFunctionParser {
    private static final List<String> AFFINE_PARAMS_NAMES = List.of("a", "b", "c", "d", "e", "f");

    private static final String PARAMS_SEPARATOR = "/";
    private static final String AFFINE_PARAMS_SEPARATOR = ",";
    private static final int COUNT_OF_AFFINE_PARAMS = 6;

    public List<AffineFunction> parseFunction(String affineParam) throws IllegalArgumentException {
        ArrayList<AffineFunction> parsedParams = new ArrayList<>();

        for (String currentParams : affineParam.split(PARAMS_SEPARATOR)) {
            HashMap<String, Double> params = new HashMap<>();

            String[] param = currentParams.split(AFFINE_PARAMS_SEPARATOR);

            for (int i = 0; i < COUNT_OF_AFFINE_PARAMS; i++) {
                double value = Double.parseDouble(param[i]);
                String paramsName = AFFINE_PARAMS_NAMES.get(i);
                params.put(paramsName, value);
            }
            double color = FunctionUtils.generateColorWithParams(params);
            parsedParams.add(new AffineFunction(params, color));
        }
        return parsedParams;
    }
}
