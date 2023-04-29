package gr.aueb.elearn.ch11;

public class PointerDriver {
    public static void main(String[] args) {
        PointerPOJO p1 = new PointerPOJO();
        PointerPOJO p2 = new PointerPOJO(2, 5);
        PointerPOJO p3 = new PointerPOJO(3, 12);

        p1.setX(7);
        p1.setY(25);

        p1.showPoint();
        p2.showPoint();
        p3.showPoint();
    }
}
