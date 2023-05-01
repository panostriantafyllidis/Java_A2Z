package gr.aueb.elearn.ch11.Point;

/**
 * Defines a point x.
 */
public class Point {
    protected int x;

    public Point(){};

    public Point(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void showPoint(){
        System.out.print("( " + x + " )");
    }
}
