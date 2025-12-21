package academy.fractalgenerator.utils;

public class Palette {
    public int[] parseColorToRgb(double c) {

        double r = 0.5 + 0.5 * Math.sin(2 * Math.PI * c);
        double g = 0.5 + 0.5 * Math.sin(2 * Math.PI * (c + 1.0/3.0));
        double b = 0.5 + 0.5 * Math.sin(2 * Math.PI * (c + 2.0/3.0));

        return new int[]{
            (int)(r * 255),
            (int)(g * 255),
            (int)(b * 255)
        };
    }
}
