package gr.aueb.elearn.ch11.Point;

public class Point3D extends Point2D {
    protected int z;

    public Point3D() {
    }


    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    @Override
    public void showPoint() {
        super.showPoint();
        System.out.print("( " + z + " )");
    }
}

