package polymorphism.MethodOverloading;

public class MethodOverloading {
    public static void main(String[] args) {
        MathUtils math = new MathUtils();

        System.out.println(math.add(2, 3));
        System.out.println(math.add(2.5, 3.5));
        System.out.println(math.add(1, 2, 3));
    }
}

class MathUtils {

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

