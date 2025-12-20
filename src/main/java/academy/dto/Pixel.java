package academy.dto;

public class Pixel {
    private int[] color;
    private int x;
    private int y;
    private int transparency;

    public Pixel(int x, int y, int[] color) {
        this.x = x;
        this.y = y;
        this.transparency = 0;
        this.color = color;
    }

    public void addHits() {
        transparency++;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setColor(int[] color) {
        this.color = color;
    }

    public int getTransparency() {
        return transparency;
    }

    public int[] getColor() {
        return color;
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
}
