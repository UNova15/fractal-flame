package academy.dto;

import java.util.function.BiFunction;

import static academy.dto.Distance.DISTANCE;
import static java.lang.Math.*;

//переделать в методы?
public enum Functions {
    LINEAR((x, y) -> new Double[]{x, y}),

    SINUSOIDAL((x, y) -> new Double[]{sin(x), sin(y)}),

    SPHERICAL((x, y) -> new Double[]{1 / pow(DISTANCE.apply(x, y), 2) * x, DISTANCE.apply(x, y), 2 * y}),

    SWIRL((x, y) -> new Double[]{x * sin(pow(DISTANCE.apply(x, y), 2)) - y * cos(pow(DISTANCE.apply(x, y), 2)),
        x * cos(pow(DISTANCE.apply(x, y), 2)) + y * sin(pow(DISTANCE.apply(x, y), 2))}),

    HORSESHOE((x, y) -> new Double[]{1 / DISTANCE.apply(x, y) * ((x - y) * (x + y)),
        1 / DISTANCE.apply(x, y) * 2 * x * y});

    private final BiFunction<Double, Double, Double[]> function;
    private double weight;

    Functions(BiFunction<Double, Double, Double[]> function) {
        this.function = function;
    }

    public Double[] apply(double x, double y) {
        return function.apply(x, y);
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }
}
