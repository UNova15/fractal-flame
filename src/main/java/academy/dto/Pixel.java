package academy.dto;

public class Pixel {
    private int x;
    private int y;
    private int countOfHits;
    private double transparency;
    private final int[] color;

    public Pixel(int x, int y, int[] color) {
        this.x = x;
        this.y = y;
        this.countOfHits = 0;
        this.color = color;
    }

    public void addHits() {
        countOfHits++;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setTransparency(double transparency){
        this.transparency = transparency;
    }

    public int getCountOfHits(){
        return countOfHits;
    }

    public void addColor(int[] color) {
        this.color[0] = (this.color[0] + color[0]) / 2;
        this.color[1] = (this.color[1] + color[1]) / 2;
        this.color[2] = (this.color[2] + color[2]) / 2;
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
        return x + "\t" + y + "\t" + countOfHits;
    }
}
