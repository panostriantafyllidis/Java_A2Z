package gr.aueb.elearn.ch11.Point;

public class Point2D extends Point {
    protected int y;

    public Point2D(){}

    public Point2D(int x, int y){
        super(x);
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public void showPoint() {
        super.showPoint();
        System.out.print("( " + y + " )");
    }
}
