package gr.aueb.elearn.ch11;

public class Pointer {
    private int x;
    private int y;

    public Pointer(){}

    public Pointer(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void showPoint(){
        System.out.println("( " + x + " , " + y + " )");
    }
}
