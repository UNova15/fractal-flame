package academy.dto;

import java.util.Arrays;

public class Picture {
    private Pixel[][] pixels;

    public Picture(int height, int width) {
        this.pixels = new Pixel[width][height];
        initialPixels(pixels);
    }

    private void initialPixels(Pixel[][] pixels) {
        for (int i = 0; i < pixels[0].length; i++) {
            for (int j = 0; j < pixels.length; j++) {
                pixels[j][i] = new Pixel(i, j, new int[]{0, 0, 0});
            }
        }
    }

    public Pixel getPixel(int x, int y) {
        return pixels[x][y];
    }

    public Pixel[][] getPixels(){
        return pixels;
    }

    public void setPixel(Pixel pixel) {
        pixels[pixel.getX()][pixel.getY()] = pixel;
    }

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder();

        for (Pixel[] pixel : pixels) {
            builder.append(Arrays.toString(pixel));
            builder.append("\n");
        }
        return builder.toString();
    }
}
