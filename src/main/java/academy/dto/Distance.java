package academy.dto;

import java.util.function.BiFunction;

public class Distance {
    public static final BiFunction<Double, Double, Double> DISTANCE = ((x, y) -> Math.sqrt((x * x + y * y)));

}
