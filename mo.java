class multiply {
    int mul(int a, int b) {
        return a*b;
    }

    double mul(int a, int b, double c) {
        return a*b*c;
    }
}

public class mo {
    public static void main(String[] args) {
        multiply m = new multiply();
        System.out.println(m.mul(4, 4));
        System.out.println(m.mul(1, 2, 3.9));
    }
}
