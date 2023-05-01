package gr.aueb.elearn.ch11.Point;

public class PointDriver {
    public static void main(String[] args) {
        Point p1 = new Point();
        Point2D p2 = new Point2D(1, 5);
        Point3D p3 = new Point3D(2, 7, 30);

        p1.showPoint();
        System.out.println();
        p2.showPoint();
        System.out.println();
        p3.showPoint();
    }
}