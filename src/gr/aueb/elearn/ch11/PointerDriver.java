package gr.aueb.elearn.ch11;

public class PointerDriver {
    public static void main(String[] args) {
        Pointer p1 = new Pointer();
        Pointer p2 = new Pointer(2, 5);
        Pointer p3 = new Pointer(3, 12);

        p1.setX(7);
        p1.setY(25);

        p1.showPoint();
        p2.showPoint();
        p3.showPoint();
    }
}
