package academy.dto;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class Pixel {
    private static final int COUNT_OF_COLORS = 3;

    private final AtomicIntegerArray color;
    private final AtomicInteger transparency;
    private int x;
    private int y;

    public Pixel(int x, int y) {
        this.x = x;
        this.y = y;
        this.transparency = new AtomicInteger(0);
        this.color = new AtomicIntegerArray(COUNT_OF_COLORS);
    }

    public void addHits() {
        transparency.incrementAndGet();
    }

    public void setTransparency(int transparency) {
        this.transparency.set(transparency);
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getCountOfColors() {
        return COUNT_OF_COLORS;
    }

    public void setColor(int[] color) {
        for (int i = 0; i < COUNT_OF_COLORS; i++) {
            this.color.getAndSet(i, color[i]);
        }
    }

    public void addColor(int[] color) {
        for (int i = 0; i < COUNT_OF_COLORS; i++) {
            this.color.getAndAdd(i, color[i]);
        }
    }

    public int getTransparency() {
        return transparency.intValue();
    }

    public int getColor(int index) {
        return color.get(index);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return x + "\t" + y + "\t" + transparency;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pixel pixel = (Pixel) o;
        return x == pixel.x
                && y == pixel.y
                && Objects.equals(color, pixel.color)
                && Objects.equals(transparency, pixel.transparency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, transparency, x, y);
    }
}
