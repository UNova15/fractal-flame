package academy.functions;

import java.util.Map;
import static java.lang.Math.*;

public class FunctionUtils {
    //TODO delete
    public static double calculateDistance(double x, double y) {
        return sqrt(x * x + y * y);
    }

    public static double generateColorWithParams(Map<String, Double> params) {
        double a = params.get("a");
        double b = params.get("b");
        double c = params.get("c");
        double d = params.get("d");
        double e = params.get("e");
        double f = params.get("f");

        double sum = Math.sin(a * 100) + Math.cos(b * 100)
            + Math.sin(c * 100) + Math.cos(d * 100)
            + Math.sin(e * 100) + Math.cos(f * 100);

        double normalized = (sum + 6) / 12;
        return normalized % 1.0;
    }
}
