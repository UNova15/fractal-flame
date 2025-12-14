package academy.parsers;

import academy.dto.AffineParam;
import java.util.ArrayList;

public class AffineParser {
    private static final String PARAMS_SEPARATOR = "/";
    private static final String AFFINE_PARAMS_SEPARATOR = ",";
    private static final int COUNT_OF_AFFINE_PARAMS = 6;

    public static ArrayList<AffineParam> parseAffineParam(String affineParam) throws NumberFormatException {
        ArrayList<AffineParam> processedParams = new ArrayList<>();

        for (String currentParams : affineParam.split(PARAMS_SEPARATOR)) {

            double[] params = new double[COUNT_OF_AFFINE_PARAMS];
            int[] color = new int[3];
            String[] param = currentParams.split(AFFINE_PARAMS_SEPARATOR);

            for (int i = 0; i < COUNT_OF_AFFINE_PARAMS; i++) {
                params[i] = Double.parseDouble(param[i]);

            }

            for (int i = COUNT_OF_AFFINE_PARAMS; i < param.length; i++) {
                color[i - COUNT_OF_AFFINE_PARAMS] = Integer.parseInt(param[i]);
            }

            processedParams.add(new AffineParam(params, color));
        }

        return processedParams;
    }

}
