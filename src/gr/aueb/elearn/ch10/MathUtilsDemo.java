package gr.aueb.elearn.ch10;

// If I was in a different package i would have to import it like this:
// import gr.aueb.elearn.
public class MathUtilsDemo {
    public static void main(String[] args) {
        int a =12;
        int b= 4;

        int add= MathUtils.add(a,b);
        int sub= MathUtils.sub(a,b);
        int div= MathUtils.div(a,b);
        int mul= MathUtils.mul(a,b);

        System.out.printf("add: %d,  sub: %d,  div: %d,  mul: %d", add,sub,div,mul );
    }
}
