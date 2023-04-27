package gr.aueb.elearn.ch11;

public class PointDriver {
    public static void main(String[] args) {
        Point p1 = new Point();
        Point p2 = new Point(2, 5);
        Point p3 = new Point(3, 12);

        p1.setX(7);
        p1.setY(25);

        p1.showPoint();
        p2.showPoint();
        p3.showPoint();
    }
}
