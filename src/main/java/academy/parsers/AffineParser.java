package academy.parsers;

import academy.dto.AffineFunction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AffineParser {
    private static final List<String> AFFINE_PARAMS_NAMES = List.of("a", "b", "c", "d", "e", "f");

    private static final String PARAMS_SEPARATOR = "/";
    private static final String AFFINE_PARAMS_SEPARATOR = ",";
    private static final int COUNT_OF_AFFINE_PARAMS = 6;
    private static final int COUNT_OF_COLORS = 3;

    public static ArrayList<AffineFunction> parseAffineParam(String affineParam) throws NumberFormatException {
        ArrayList<AffineFunction> processedParams = new ArrayList<>();

        for (String currentParams : affineParam.split(PARAMS_SEPARATOR)) {
            HashMap<String, Double> params = new HashMap<>();

            int[] color = new int[COUNT_OF_COLORS];
            String[] param = currentParams.split(AFFINE_PARAMS_SEPARATOR);

            for (int i = 0; i < COUNT_OF_AFFINE_PARAMS; i++) {
                double value = Double.parseDouble(param[i]);
                String paramsName = AFFINE_PARAMS_NAMES.get(i);
                params.put(paramsName, value);
            }

            for (int i = COUNT_OF_AFFINE_PARAMS; i < param.length; i++) {
                color[i - COUNT_OF_AFFINE_PARAMS] = Integer.parseInt(param[i]);
            }

            processedParams.add(new AffineFunction(params, color));
        }
        return processedParams;
    }

}
